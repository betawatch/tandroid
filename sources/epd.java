// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class epd extends xgd {
    public final /* synthetic */ lpd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public epd(lpd lpdVar) {
        super((byte) 1);
        this.c = lpdVar;
    }

    @Override // xgd
    public final void T(vr vrVar, String str, String str2, boolean z) {
        lpd lpdVar = this.c;
        lpdVar.u = vrVar;
        lpdVar.v = str;
        rjf rjfVar = new rjf(new Status(0, null, null, null), vrVar, str, str2, z);
        synchronized (lpdVar.s) {
            TaskCompletionSource taskCompletionSource = lpdVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(rjfVar);
            }
            lpdVar.p = null;
        }
    }

    @Override // xgd
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // xgd
    public final void W(int i) {
        lpd lpdVar = this.c;
        lpd.g(lpdVar, i);
        if (lpdVar.E != null) {
            lpd.k(lpdVar).post(new ood(this, i, (byte) 2));
        }
    }

    @Override // xgd
    public final void X(int i) {
        lpd.g(this.c, i);
    }

    @Override // xgd
    public final void Y(mfd mfdVar) {
        lpd.k(this.c).post(new vu4((Object) this, (Object) mfdVar, (byte) 20));
    }

    @Override // xgd
    public final void Z(int i) {
        lpd.g(this.c, i);
    }

    @Override // xgd
    public final void b0(int i) {
        lpd.k(this.c).post(new ood(this, i, (byte) 1));
    }

    @Override // xgd
    public final void c0(yfd yfdVar) {
        lpd.k(this.c).post(new ewd(this, yfdVar, (byte) 17));
    }

    @Override // xgd
    public final void d0(int i) {
        lpd.k(this.c).post(new ood(this, i, (byte) 0));
    }

    @Override // xgd
    public final void e0(long j) {
        lpd.f(this.c, j, 0);
    }

    @Override // xgd
    public final void f0(int i, long j) {
        lpd.f(this.c, j, i);
    }

    @Override // xgd
    public final void h0(int i) {
        lpd.k(this.c).post(new ood(this, i, (byte) 3));
    }

    @Override // xgd
    public final void i0(String str, String str2) {
        lpd.H.b("Receive (type=text, ns=%s) %s", str, str2);
        lpd.k(this.c).post(new jz1(this, str, str2, false, (byte) 5));
    }
}
