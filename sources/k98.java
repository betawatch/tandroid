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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class k98 implements RequestDelegate {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ TL_account.getPasswordSettings c;
    public final /* synthetic */ String d;
    public final /* synthetic */ u98 e;

    public k98(u98 u98Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = u98Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        ir5 ir5Var;
        ir5 ir5Var2;
        int i2;
        u98 u98Var = this.e;
        if (u98Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) u98Var).currentAccount;
            ilc h = ilc.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        bm.w1(this.e.Z[0]);
        u98 u98Var2 = this.e;
        u98Var2.g1 = true;
        long j = u98Var2.c;
        u98 u98Var3 = new u98(j == 0 ? 8 : 0, j, u98Var2.h, u98Var2.r, u98Var2.d, u98Var2.e, u98Var2.n, u98Var2.E, u98Var2.K);
        u98 u98Var4 = this.e;
        u98Var3.e1 = u98Var4.e1;
        i = ((e) u98Var4).currentAccount;
        ((e) u98Var3).currentAccount = i;
        u98 u98Var5 = this.e;
        u98Var3.f1 = u98Var5.f1;
        u98Var3.d1 = u98Var5.d1;
        u98Var3.c1 = u98Var5.c1;
        u98Var3.D1 = u98Var5.D1;
        ir5Var = ((e) u98Var5).parentLayout;
        if (ir5Var != null) {
            ir5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) ir5Var2).h()) {
                this.e.i1 = u98Var3;
                return;
            }
        }
        this.e.presentFragment(u98Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        u98 u98Var = this.e;
        TL_account.Password password = u98Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = e1a.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        i = ((e) u98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new h98(this, (byte) 2));
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error == null) {
            Utilities.e.b(new qi7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
            return;
        }
        if (!"SRP_ID_INVALID".equals(tL_error.text)) {
            bm.f3(new ky6((Object) this, this.a, (Object) tL_error, (byte) 9));
            return;
        }
        TL_account.getPassword getpassword = new TL_account.getPassword();
        i = ((e) this.e).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(getpassword, new fa1((byte) 7, this, this.a), 8);
    }
}
