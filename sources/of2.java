// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of2 implements ph7, fd, ga9, ha9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg2 b;

    public /* synthetic */ of2(lg2 lg2Var, byte b) {
        this.a = b;
        this.b = lg2Var;
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        lg2 lg2Var = this.b;
        if (lg2Var.getParentActivity() != null) {
            xa9 adapter = lg2Var.c.getAdapter();
            hg2 hg2Var = lg2Var.a;
            if (adapter == hg2Var) {
                return lg2Var.h0(hg2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // ga9
    public final void h(float f, float f2, int i, View view) {
        this.b.r0(i, view);
    }

    @Override // ga9
    public final boolean r(View view) {
        return false;
    }

    @Override // ph7
    public final void run(long j) {
        this.b.s0(j);
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        lg2 lg2Var = this.b;
        switch (b) {
            case 1:
                lg2Var.x0();
                break;
            default:
                lg2Var.finishFragment();
                break;
        }
    }

    @Override // ga9
    public final void m(View view, float f, float f2) {
    }
}
