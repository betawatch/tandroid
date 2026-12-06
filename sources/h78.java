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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h78 implements RequestDelegate {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ TL_account.getPasswordSettings c;
    public final /* synthetic */ String d;
    public final /* synthetic */ r78 e;

    public h78(r78 r78Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = r78Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        fp5 fp5Var;
        fp5 fp5Var2;
        int i2;
        r78 r78Var = this.e;
        if (r78Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) r78Var).currentAccount;
            uic h = uic.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        ul.v1(this.e.Z[0]);
        r78 r78Var2 = this.e;
        r78Var2.g1 = true;
        long j = r78Var2.c;
        r78 r78Var3 = new r78(j == 0 ? 8 : 0, j, r78Var2.h, r78Var2.r, r78Var2.d, r78Var2.e, r78Var2.n, r78Var2.E, r78Var2.K);
        r78 r78Var4 = this.e;
        r78Var3.e1 = r78Var4.e1;
        i = ((e) r78Var4).currentAccount;
        ((e) r78Var3).currentAccount = i;
        r78 r78Var5 = this.e;
        r78Var3.f1 = r78Var5.f1;
        r78Var3.d1 = r78Var5.d1;
        r78Var3.c1 = r78Var5.c1;
        r78Var3.D1 = r78Var5.D1;
        fp5Var = ((e) r78Var5).parentLayout;
        if (fp5Var != null) {
            fp5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) fp5Var2).h()) {
                this.e.i1 = r78Var3;
                return;
            }
        }
        this.e.presentFragment(r78Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        r78 r78Var = this.e;
        TL_account.Password password = r78Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = gz9.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        i = ((e) r78Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new e78(this, (byte) 2));
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error == null) {
            Utilities.e.b(new hg7((Object) this, (Object) tLObject, (Object) this.d, this.a, (byte) 10));
            return;
        }
        if (!"SRP_ID_INVALID".equals(tL_error.text)) {
            ul.e3(new jw6((Object) this, this.a, (Object) tL_error, (byte) 10));
            return;
        }
        TL_account.getPassword getpassword = new TL_account.getPassword();
        i = ((e) this.e).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(getpassword, new w91((byte) 7, this, this.a), 8);
    }
}
