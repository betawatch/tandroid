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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hg8 implements RequestDelegate {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ irc c;
    public final /* synthetic */ String d;
    public final /* synthetic */ rg8 e;

    public hg8(rg8 rg8Var, boolean z, byte[] bArr, irc ircVar, String str) {
        this.e = rg8Var;
        this.a = z;
        this.b = bArr;
        this.c = ircVar;
        this.d = str;
    }

    public final void a() {
        int i;
        ww5 ww5Var;
        ww5 ww5Var2;
        int i2;
        rg8 rg8Var = this.e;
        if (rg8Var.c0 == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) rg8Var).currentAccount;
            aee h = aee.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.i1;
            h.p0 = SystemClock.elapsedRealtime();
            h.n0 = bArr;
            h.o0 = bArr2;
        }
        an.x1(this.e.c0[0]);
        rg8 rg8Var2 = this.e;
        rg8Var2.j1 = true;
        long j = rg8Var2.c;
        rg8 rg8Var3 = new rg8(j == 0 ? 8 : 0, j, rg8Var2.h, rg8Var2.r, rg8Var2.d, rg8Var2.e, rg8Var2.n, rg8Var2.H, rg8Var2.N);
        rg8 rg8Var4 = this.e;
        rg8Var3.h1 = rg8Var4.h1;
        i = ((e) rg8Var4).currentAccount;
        ((e) rg8Var3).currentAccount = i;
        rg8 rg8Var5 = this.e;
        rg8Var3.i1 = rg8Var5.i1;
        rg8Var3.g1 = rg8Var5.g1;
        rg8Var3.f1 = rg8Var5.f1;
        rg8Var3.G1 = rg8Var5.G1;
        ww5Var = ((e) rg8Var5).parentLayout;
        if (ww5Var != null) {
            ww5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) ww5Var2).i()) {
                this.e.l1 = rg8Var3;
                return;
            }
        }
        this.e.presentFragment(rg8Var3, true);
    }

    public final void b() {
        int i;
        vtc vtcVar = new vtc();
        rg8 rg8Var = this.e;
        TL_account.Password password = rg8Var.N;
        f5c f5cVar = password.current_algo;
        if (f5cVar instanceof g5c) {
            vtcVar.password = o4h.d(this.b, password.srp_id, password.srp_B, (g5c) f5cVar);
        }
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        vtcVar.new_settings = passwordinputsettings;
        passwordinputsettings.new_secure_settings = new y6c();
        y6c y6cVar = vtcVar.new_settings.new_secure_settings;
        y6cVar.secure_secret = new byte[0];
        y6cVar.secure_algo = new r6c();
        TL_account.passwordInputSettings passwordinputsettings2 = vtcVar.new_settings;
        passwordinputsettings2.new_secure_settings.secure_secret_id = 0L;
        passwordinputsettings2.flags |= 4;
        i = ((e) rg8Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new eg8(this, (byte) 2));
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error == null) {
            Utilities.e.b(new zo7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
            return;
        }
        if (!"SRP_ID_INVALID".equals(tL_error.text)) {
            an.h3(new k47((Object) this, this.a, (Object) tL_error, (byte) 10));
            return;
        }
        hrc hrcVar = new hrc();
        i = ((e) this.e).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(hrcVar, new ob1((byte) 7, this, this.a), 8);
    }
}
