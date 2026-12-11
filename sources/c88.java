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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c88 implements RequestDelegate {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ TL_account.getPasswordSettings c;
    public final /* synthetic */ String d;
    public final /* synthetic */ m88 e;

    public c88(m88 m88Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = m88Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        iq5 iq5Var;
        iq5 iq5Var2;
        int i2;
        m88 m88Var = this.e;
        if (m88Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) m88Var).currentAccount;
            djc h = djc.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        am.w1(this.e.Z[0]);
        m88 m88Var2 = this.e;
        m88Var2.g1 = true;
        long j = m88Var2.c;
        m88 m88Var3 = new m88(j == 0 ? 8 : 0, j, m88Var2.h, m88Var2.r, m88Var2.d, m88Var2.e, m88Var2.n, m88Var2.E, m88Var2.K);
        m88 m88Var4 = this.e;
        m88Var3.e1 = m88Var4.e1;
        i = ((e) m88Var4).currentAccount;
        ((e) m88Var3).currentAccount = i;
        m88 m88Var5 = this.e;
        m88Var3.f1 = m88Var5.f1;
        m88Var3.d1 = m88Var5.d1;
        m88Var3.c1 = m88Var5.c1;
        m88Var3.D1 = m88Var5.D1;
        iq5Var = ((e) m88Var5).parentLayout;
        if (iq5Var != null) {
            iq5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) iq5Var2).h()) {
                this.e.i1 = m88Var3;
                return;
            }
        }
        this.e.presentFragment(m88Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        m88 m88Var = this.e;
        TL_account.Password password = m88Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = sz9.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        i = ((e) m88Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new z78(this, (byte) 2));
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error == null) {
            Utilities.e.b(new nh7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
            return;
        }
        if (!"SRP_ID_INVALID".equals(tL_error.text)) {
            am.f3(new jx6((Object) this, this.a, (Object) tL_error, (byte) 9));
            return;
        }
        TL_account.getPassword getpassword = new TL_account.getPassword();
        i = ((e) this.e).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(getpassword, new ca1((byte) 7, this, this.a), 8);
    }
}
