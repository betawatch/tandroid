// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh2 implements ym7, vd, qh9, rh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji2 b;

    public /* synthetic */ mh2(ji2 ji2Var, byte b) {
        this.a = b;
        this.b = ji2Var;
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        ji2 ji2Var = this.b;
        if (ji2Var.getParentActivity() != null) {
            gi9 adapter = ji2Var.c.getAdapter();
            fi2 fi2Var = ji2Var.a;
            if (adapter == fi2Var) {
                return ji2Var.i0(fi2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // qh9
    public final void f(float f, float f2, int i, View view) {
        this.b.t0(i, view);
    }

    @Override // ym7
    public final void run(long j) {
        this.b.u0(j);
    }

    @Override // vd
    public final void u(de deVar, int i) {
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

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }
}
