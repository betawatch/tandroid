// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bud extends vld {
    public final /* synthetic */ iud c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bud(iud iudVar) {
        super((byte) 1);
        this.c = iudVar;
    }

    @Override // vld
    public final void T(vs vsVar, String str, String str2, boolean z) {
        iud iudVar = this.c;
        iudVar.u = vsVar;
        iudVar.v = str;
        oof oofVar = new oof(new Status(0, null, null, null), vsVar, str, str2, z);
        synchronized (iudVar.s) {
            TaskCompletionSource taskCompletionSource = iudVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(oofVar);
            }
            iudVar.p = null;
        }
    }

    @Override // vld
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // vld
    public final void W(int i) {
        iud iudVar = this.c;
        iud.g(iudVar, i);
        if (iudVar.E != null) {
            iud.k(iudVar).post(new ltd(this, i, (byte) 2));
        }
    }

    @Override // vld
    public final void X(int i) {
        iud.g(this.c, i);
    }

    @Override // vld
    public final void Y(kkd kkdVar) {
        iud.k(this.c).post(new tw4((Object) this, (Object) kkdVar, (byte) 20));
    }

    @Override // vld
    public final void Z(int i) {
        iud.g(this.c, i);
    }

    @Override // vld
    public final void b0(int i) {
        iud.k(this.c).post(new ltd(this, i, (byte) 1));
    }

    @Override // vld
    public final void c0(wkd wkdVar) {
        iud.k(this.c).post(new b1e(this, wkdVar, (byte) 17));
    }

    @Override // vld
    public final void d0(int i) {
        iud.k(this.c).post(new ltd(this, i, (byte) 0));
    }

    @Override // vld
    public final void e0(long j) {
        iud.f(this.c, j, 0);
    }

    @Override // vld
    public final void f0(int i, long j) {
        iud.f(this.c, j, i);
    }

    @Override // vld
    public final void h0(int i) {
        iud.k(this.c).post(new ltd(this, i, (byte) 3));
    }

    @Override // vld
    public final void i0(String str, String str2) {
        iud.H.b("Receive (type=text, ns=%s) %s", str, str2);
        iud.k(this.c).post(new b02(this, str, str2, false, (byte) 5));
    }
}
