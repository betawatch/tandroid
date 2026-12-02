// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg2 implements pi7, ed, jb9, kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh2 b;

    public /* synthetic */ hg2(eh2 eh2Var, byte b) {
        this.a = b;
        this.b = eh2Var;
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        eh2 eh2Var = this.b;
        if (eh2Var.getParentActivity() != null) {
            cc9 adapter = eh2Var.c.getAdapter();
            ah2 ah2Var = eh2Var.a;
            if (adapter == ah2Var) {
                return eh2Var.i0(ah2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // jb9
    public final boolean f0(View view) {
        return false;
    }

    @Override // jb9
    public final void h(float f, float f2, int i, View view) {
        this.b.s0(i, view);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        eh2 eh2Var = this.b;
        switch (b) {
            case 1:
                eh2Var.y0();
                break;
            default:
                eh2Var.finishFragment();
                break;
        }
    }

    @Override // pi7
    public final void run(long j) {
        this.b.t0(j);
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
    }
}
