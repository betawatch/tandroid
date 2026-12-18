// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi2 implements mr7, wd, qm9, rm9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj2 b;

    public /* synthetic */ pi2(mj2 mj2Var, byte b) {
        this.a = b;
        this.b = mj2Var;
    }

    @Override // qm9
    public final boolean J(View view) {
        return false;
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        mj2 mj2Var = this.b;
        if (mj2Var.getParentActivity() != null) {
            gn9 adapter = mj2Var.c.getAdapter();
            ij2 ij2Var = mj2Var.a;
            if (adapter == ij2Var) {
                return mj2Var.p0(ij2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // qm9
    public final void f(float f, float f2, int i, View view) {
        this.b.A0(i, view);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        mj2 mj2Var = this.b;
        switch (b) {
            case 1:
                mj2Var.G0();
                break;
            default:
                mj2Var.finishFragment();
                break;
        }
    }

    @Override // mr7
    public final void run(long j) {
        this.b.B0(j);
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
    }
}
