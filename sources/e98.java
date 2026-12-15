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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class e98 implements RequestDelegate {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ TL_account.getPasswordSettings c;
    public final /* synthetic */ String d;
    public final /* synthetic */ o98 e;

    public e98(o98 o98Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = o98Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        dr5 dr5Var;
        dr5 dr5Var2;
        int i2;
        o98 o98Var = this.e;
        if (o98Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) o98Var).currentAccount;
            wkc h = wkc.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        bm.w1(this.e.Z[0]);
        o98 o98Var2 = this.e;
        o98Var2.g1 = true;
        long j = o98Var2.c;
        o98 o98Var3 = new o98(j == 0 ? 8 : 0, j, o98Var2.h, o98Var2.r, o98Var2.d, o98Var2.e, o98Var2.n, o98Var2.E, o98Var2.K);
        o98 o98Var4 = this.e;
        o98Var3.e1 = o98Var4.e1;
        i = ((e) o98Var4).currentAccount;
        ((e) o98Var3).currentAccount = i;
        o98 o98Var5 = this.e;
        o98Var3.f1 = o98Var5.f1;
        o98Var3.d1 = o98Var5.d1;
        o98Var3.c1 = o98Var5.c1;
        o98Var3.D1 = o98Var5.D1;
        dr5Var = ((e) o98Var5).parentLayout;
        if (dr5Var != null) {
            dr5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) dr5Var2).h()) {
                this.e.i1 = o98Var3;
                return;
            }
        }
        this.e.presentFragment(o98Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        o98 o98Var = this.e;
        TL_account.Password password = o98Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = y0a.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        i = ((e) o98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new b98(this, (byte) 2));
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error == null) {
            Utilities.e.b(new ki7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
            return;
        }
        if (!"SRP_ID_INVALID".equals(tL_error.text)) {
            bm.f3(new ey6((Object) this, this.a, (Object) tL_error, (byte) 9));
            return;
        }
        TL_account.getPassword getpassword = new TL_account.getPassword();
        i = ((e) this.e).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(getpassword, new fa1((byte) 7, this, this.a), 8);
    }
}
