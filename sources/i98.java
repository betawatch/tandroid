// default package

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class i98 implements RequestDelegate {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ TL_account.getPasswordSettings c;
    public final /* synthetic */ String d;
    public final /* synthetic */ s98 e;

    public i98(s98 s98Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = s98Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        gr5 gr5Var;
        gr5 gr5Var2;
        int i2;
        s98 s98Var = this.e;
        if (s98Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) s98Var).currentAccount;
            glc h = glc.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        bm.w1(this.e.Z[0]);
        s98 s98Var2 = this.e;
        s98Var2.g1 = true;
        long j = s98Var2.c;
        s98 s98Var3 = new s98(j == 0 ? 8 : 0, j, s98Var2.h, s98Var2.r, s98Var2.d, s98Var2.e, s98Var2.n, s98Var2.E, s98Var2.K);
        s98 s98Var4 = this.e;
        s98Var3.e1 = s98Var4.e1;
        i = ((e) s98Var4).currentAccount;
        ((e) s98Var3).currentAccount = i;
        s98 s98Var5 = this.e;
        s98Var3.f1 = s98Var5.f1;
        s98Var3.d1 = s98Var5.d1;
        s98Var3.c1 = s98Var5.c1;
        s98Var3.D1 = s98Var5.D1;
        gr5Var = ((e) s98Var5).parentLayout;
        if (gr5Var != null) {
            gr5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) gr5Var2).h()) {
                this.e.i1 = s98Var3;
                return;
            }
        }
        this.e.presentFragment(s98Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        s98 s98Var = this.e;
        TL_account.Password password = s98Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = c1a.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        }
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        updatepasswordsettings.new_settings = passwordinputsettings;
        passwordinputsettings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
        TLRPC.TL_secureSecretSettings tL_secureSecretSettings = updatepasswordsettings.new_settings.new_secure_settings;
        tL_secureSecretSettings.secure_secret = new byte[0];
        tL_secureSecretSettings.secure_algo = new TLRPC.TL_securePasswordKdfAlgoUnknown();
        TL_account.passwordInputSettings passwordinputsettings2 = updatepasswordsettings.new_settings;
        passwordinputsettings2.new_secure_settings.secure_secret_id = 0L;
        passwordinputsettings2.flags |= 4;
        i = ((e) s98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new f98(this, (byte) 2));
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error == null) {
            Utilities.e.b(new oi7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
            return;
        }
        if (!"SRP_ID_INVALID".equals(tL_error.text)) {
            bm.f3(new iy6((Object) this, this.a, (Object) tL_error, (byte) 9));
            return;
        }
        TL_account.getPassword getpassword = new TL_account.getPassword();
        i = ((e) this.e).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(getpassword, new fa1((byte) 7, this, this.a), 8);
    }
}
