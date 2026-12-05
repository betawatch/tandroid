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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class a78 implements RequestDelegate {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ TL_account.getPasswordSettings c;
    public final /* synthetic */ String d;
    public final /* synthetic */ k78 e;

    public a78(k78 k78Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = k78Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        zo5 zo5Var;
        zo5 zo5Var2;
        int i2;
        k78 k78Var = this.e;
        if (k78Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) k78Var).currentAccount;
            nic h = nic.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        pl.v1(this.e.Z[0]);
        k78 k78Var2 = this.e;
        k78Var2.g1 = true;
        long j = k78Var2.c;
        k78 k78Var3 = new k78(j == 0 ? 8 : 0, j, k78Var2.h, k78Var2.r, k78Var2.d, k78Var2.e, k78Var2.n, k78Var2.E, k78Var2.K);
        k78 k78Var4 = this.e;
        k78Var3.e1 = k78Var4.e1;
        i = ((e) k78Var4).currentAccount;
        ((e) k78Var3).currentAccount = i;
        k78 k78Var5 = this.e;
        k78Var3.f1 = k78Var5.f1;
        k78Var3.d1 = k78Var5.d1;
        k78Var3.c1 = k78Var5.c1;
        k78Var3.D1 = k78Var5.D1;
        zo5Var = ((e) k78Var5).parentLayout;
        if (zo5Var != null) {
            zo5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) zo5Var2).h()) {
                this.e.i1 = k78Var3;
                return;
            }
        }
        this.e.presentFragment(k78Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        k78 k78Var = this.e;
        TL_account.Password password = k78Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = vy9.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        i = ((e) k78Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new x68(this, (byte) 2));
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error == null) {
            Utilities.e.b(new ag7((Object) this, (Object) tLObject, (Object) this.d, this.a, (byte) 10));
            return;
        }
        if (!"SRP_ID_INVALID".equals(tL_error.text)) {
            pl.e3(new dw6((Object) this, this.a, (Object) tL_error, (byte) 9));
            return;
        }
        TL_account.getPassword getpassword = new TL_account.getPassword();
        i = ((e) this.e).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(getpassword, new r91((byte) 7, this, this.a), 8);
    }
}
