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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p28 implements RequestDelegate {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ TL_account.getPasswordSettings c;
    public final /* synthetic */ String d;
    public final /* synthetic */ z28 e;

    public p28(z28 z28Var, boolean z, byte[] bArr, TL_account.getPasswordSettings getpasswordsettings, String str) {
        this.e = z28Var;
        this.a = z;
        this.b = bArr;
        this.c = getpasswordsettings;
        this.d = str;
    }

    public final void a() {
        int i;
        vl5 vl5Var;
        vl5 vl5Var2;
        int i2;
        z28 z28Var = this.e;
        if (z28Var.Z == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) z28Var).currentAccount;
            pdc h = pdc.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.f1;
            h.m0 = SystemClock.elapsedRealtime();
            h.k0 = bArr;
            h.l0 = bArr2;
        }
        gl.u1(this.e.Z[0]);
        z28 z28Var2 = this.e;
        z28Var2.g1 = true;
        long j = z28Var2.c;
        z28 z28Var3 = new z28(j == 0 ? 8 : 0, j, z28Var2.h, z28Var2.r, z28Var2.d, z28Var2.e, z28Var2.n, z28Var2.E, z28Var2.K);
        z28 z28Var4 = this.e;
        z28Var3.e1 = z28Var4.e1;
        i = ((e) z28Var4).currentAccount;
        ((e) z28Var3).currentAccount = i;
        z28 z28Var5 = this.e;
        z28Var3.f1 = z28Var5.f1;
        z28Var3.d1 = z28Var5.d1;
        z28Var3.c1 = z28Var5.c1;
        z28Var3.D1 = z28Var5.D1;
        vl5Var = ((e) z28Var5).parentLayout;
        if (vl5Var != null) {
            vl5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) vl5Var2).h()) {
                this.e.i1 = z28Var3;
                return;
            }
        }
        this.e.presentFragment(z28Var3, true);
    }

    public final void b() {
        int i;
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        z28 z28Var = this.e;
        TL_account.Password password = z28Var.K;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            updatepasswordsettings.password = nu9.d(this.b, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
        i = ((e) z28Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new m28(this, (byte) 2));
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error == null) {
            Utilities.e.c(new tc7((Object) this, (Object) tLObject, (Object) this.d, this.a, (byte) 8));
            return;
        }
        if (!"SRP_ID_INVALID".equals(tL_error.text)) {
            gl.d3(new zs6((Object) this, this.a, (Object) tL_error, (byte) 9));
            return;
        }
        TL_account.getPassword getpassword = new TL_account.getPassword();
        i = ((e) this.e).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(getpassword, new s81((byte) 7, this, this.a), 8);
    }
}
