// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh2 implements wl7, vd, vf9, wf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji2 b;

    public /* synthetic */ mh2(ji2 ji2Var, byte b) {
        this.a = b;
        this.b = ji2Var;
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        ji2 ji2Var = this.b;
        if (ji2Var.getParentActivity() != null) {
            lg9 adapter = ji2Var.c.getAdapter();
            fi2 fi2Var = ji2Var.a;
            if (adapter == fi2Var) {
                return ji2Var.j0(fi2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // vf9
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

    @Override // wl7
    public final void run(long j) {
        this.b.u0(j);
    }

    @Override // vf9
    public final boolean z(View view) {
        return false;
    }

    @Override // vf9
    public final void l(View view, float f, float f2) {
    }
}
