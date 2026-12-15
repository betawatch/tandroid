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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class h98 implements RequestDelegate {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ TL_account.getPasswordSettings c;
    public final /* synthetic */ String d;
    public final /* synthetic */ r98 e;

    public h98(r98 r98Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = r98Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        fr5 fr5Var;
        fr5 fr5Var2;
        int i2;
        r98 r98Var = this.e;
        if (r98Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) r98Var).currentAccount;
            dlc h = dlc.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        bm.w1(this.e.Z[0]);
        r98 r98Var2 = this.e;
        r98Var2.g1 = true;
        long j = r98Var2.c;
        r98 r98Var3 = new r98(j == 0 ? 8 : 0, j, r98Var2.h, r98Var2.r, r98Var2.d, r98Var2.e, r98Var2.n, r98Var2.E, r98Var2.K);
        r98 r98Var4 = this.e;
        r98Var3.e1 = r98Var4.e1;
        i = ((e) r98Var4).currentAccount;
        ((e) r98Var3).currentAccount = i;
        r98 r98Var5 = this.e;
        r98Var3.f1 = r98Var5.f1;
        r98Var3.d1 = r98Var5.d1;
        r98Var3.c1 = r98Var5.c1;
        r98Var3.D1 = r98Var5.D1;
        fr5Var = ((e) r98Var5).parentLayout;
        if (fr5Var != null) {
            fr5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) fr5Var2).h()) {
                this.e.i1 = r98Var3;
                return;
            }
        }
        this.e.presentFragment(r98Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        r98 r98Var = this.e;
        TL_account.Password password = r98Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = b1a.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        i = ((e) r98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new e98(this, (byte) 2));
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error == null) {
            Utilities.e.b(new ni7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
            return;
        }
        if (!"SRP_ID_INVALID".equals(tL_error.text)) {
            bm.f3(new hy6((Object) this, this.a, (Object) tL_error, (byte) 9));
            return;
        }
        TL_account.getPassword getpassword = new TL_account.getPassword();
        i = ((e) this.e).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(getpassword, new fa1((byte) 7, this, this.a), 8);
    }
}
