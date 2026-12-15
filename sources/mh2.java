// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh2 implements ql7, vd, pf9, qf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji2 b;

    public /* synthetic */ mh2(ji2 ji2Var, byte b) {
        this.a = b;
        this.b = ji2Var;
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        ji2 ji2Var = this.b;
        if (ji2Var.getParentActivity() != null) {
            fg9 adapter = ji2Var.c.getAdapter();
            fi2 fi2Var = ji2Var.a;
            if (adapter == fi2Var) {
                return ji2Var.j0(fi2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // pf9
    public final void g(float f, float f2, int i, View view) {
        this.b.t0(i, view);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        ji2 ji2Var = this.b;
        switch (b) {
            case 1:
                ji2Var.z0();
                break;
            default:
                ji2Var.finishFragment();
                break;
        }
    }

    @Override // ql7
    public final void run(long j) {
        this.b.u0(j);
    }

    @Override // pf9
    public final boolean z(View view) {
        return false;
    }

    @Override // pf9
    public final void l(View view, float f, float f2) {
    }
}
