// default package

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l98 implements RequestDelegate {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ xkd c;
    public final /* synthetic */ String d;
    public final /* synthetic */ u98 e;

    public l98(u98 u98Var, boolean z, byte[] bArr, xkd xkdVar, String str) {
        this.e = u98Var;
        this.a = z;
        this.b = bArr;
        this.c = xkdVar;
        this.d = str;
    }

    public final void a() {
        int i;
        jr5 jr5Var;
        jr5 jr5Var2;
        int i2;
        u98 u98Var = this.e;
        if (u98Var.c0 == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) u98Var).currentAccount;
            b6f h = b6f.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.i1;
            h.p0 = SystemClock.elapsedRealtime();
            h.n0 = bArr;
            h.o0 = bArr2;
        }
        nm.x1(this.e.c0[0]);
        u98 u98Var2 = this.e;
        u98Var2.j1 = true;
        long j = u98Var2.c;
        u98 u98Var3 = new u98(j == 0 ? 8 : 0, j, u98Var2.h, u98Var2.r, u98Var2.d, u98Var2.e, u98Var2.n, u98Var2.H, u98Var2.N);
        u98 u98Var4 = this.e;
        u98Var3.h1 = u98Var4.h1;
        i = ((e) u98Var4).currentAccount;
        ((e) u98Var3).currentAccount = i;
        u98 u98Var5 = this.e;
        u98Var3.i1 = u98Var5.i1;
        u98Var3.g1 = u98Var5.g1;
        u98Var3.f1 = u98Var5.f1;
        u98Var3.G1 = u98Var5.G1;
        jr5Var = ((e) u98Var5).parentLayout;
        if (jr5Var != null) {
            jr5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) jr5Var2).i()) {
                this.e.l1 = u98Var3;
                return;
            }
        }
        this.e.presentFragment(u98Var3, true);
    }

    public final void b() {
        int i;
        ind indVar = new ind();
        u98 u98Var = this.e;
        p3d p3dVar = u98Var.N;
        vhc vhcVar = p3dVar.current_algo;
        if (vhcVar instanceof whc) {
            indVar.password = qwh.d(this.b, p3dVar.srp_id, p3dVar.srp_B, (whc) vhcVar);
        }
        q3d q3dVar = new q3d();
        indVar.new_settings = q3dVar;
        q3dVar.new_secure_settings = new enc();
        enc encVar = indVar.new_settings.new_secure_settings;
        encVar.secure_secret = new byte[0];
        encVar.secure_algo = new xmc();
        q3d q3dVar2 = indVar.new_settings;
        q3dVar2.new_secure_settings.secure_secret_id = 0L;
        q3dVar2.flags |= 4;
        i = ((e) u98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new i98(this, (byte) 2));
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        if (tL_error == null) {
            Utilities.e.b(new ki7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
        } else {
            if (!"SRP_ID_INVALID".equals(tL_error.text)) {
                nm.h3(new dy6((Object) this, this.a, (Object) tL_error, (byte) 10));
                return;
            }
            wkd wkdVar = new wkd();
            i = ((e) this.e).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(wkdVar, new ka1(this, this.a, (byte) 7), 8);
        }
    }
}
