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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m88 implements RequestDelegate {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ TL_account.getPasswordSettings c;
    public final /* synthetic */ String d;
    public final /* synthetic */ w88 e;

    public m88(w88 w88Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = w88Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        jq5 jq5Var;
        jq5 jq5Var2;
        int i2;
        w88 w88Var = this.e;
        if (w88Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) w88Var).currentAccount;
            njc h = njc.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        bm.w1(this.e.Z[0]);
        w88 w88Var2 = this.e;
        w88Var2.g1 = true;
        long j = w88Var2.c;
        w88 w88Var3 = new w88(j == 0 ? 8 : 0, j, w88Var2.h, w88Var2.r, w88Var2.d, w88Var2.e, w88Var2.n, w88Var2.E, w88Var2.K);
        w88 w88Var4 = this.e;
        w88Var3.e1 = w88Var4.e1;
        i = ((e) w88Var4).currentAccount;
        ((e) w88Var3).currentAccount = i;
        w88 w88Var5 = this.e;
        w88Var3.f1 = w88Var5.f1;
        w88Var3.d1 = w88Var5.d1;
        w88Var3.c1 = w88Var5.c1;
        w88Var3.D1 = w88Var5.D1;
        jq5Var = ((e) w88Var5).parentLayout;
        if (jq5Var != null) {
            jq5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) jq5Var2).h()) {
                this.e.i1 = w88Var3;
                return;
            }
        }
        this.e.presentFragment(w88Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        w88 w88Var = this.e;
        TL_account.Password password = w88Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = b0a.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        i = ((e) w88Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new j88(this, (byte) 2));
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error == null) {
            Utilities.e.b(new nh7((Object) this, (Object) tLObject, (Object) this.d, this.a, (byte) 10));
            return;
        }
        if (!"SRP_ID_INVALID".equals(tL_error.text)) {
            bm.f3(new ox6((Object) this, this.a, (Object) tL_error, (byte) 10));
            return;
        }
        TL_account.getPassword getpassword = new TL_account.getPassword();
        i = ((e) this.e).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(getpassword, new ca1((byte) 7, this, this.a), 8);
    }
}
