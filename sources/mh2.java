// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh2 implements tl7, vd, sf9, tf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji2 b;

    public /* synthetic */ mh2(ji2 ji2Var, byte b) {
        this.a = b;
        this.b = ji2Var;
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        ji2 ji2Var = this.b;
        if (ji2Var.getParentActivity() != null) {
            ig9 adapter = ji2Var.c.getAdapter();
            fi2 fi2Var = ji2Var.a;
            if (adapter == fi2Var) {
                return ji2Var.j0(fi2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // sf9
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

    @Override // tl7
    public final void run(long j) {
        this.b.u0(j);
    }

    @Override // sf9
    public final boolean z(View view) {
        return false;
    }

    @Override // sf9
    public final void l(View view, float f, float f2) {
    }
}
