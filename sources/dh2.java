// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh2 implements gl7, vd, we9, xe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ai2 b;

    public /* synthetic */ dh2(ai2 ai2Var, byte b) {
        this.a = b;
        this.b = ai2Var;
    }

    @Override // we9
    public final void c(float f, float f2, int i, View view) {
        this.b.s0(i, view);
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        ai2 ai2Var = this.b;
        if (ai2Var.getParentActivity() != null) {
            mf9 adapter = ai2Var.c.getAdapter();
            wh2 wh2Var = ai2Var.a;
            if (adapter == wh2Var) {
                return ai2Var.i0(wh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        ai2 ai2Var = this.b;
        switch (b) {
            case 1:
                ai2Var.y0();
                break;
            default:
                ai2Var.finishFragment();
                break;
        }
    }

    @Override // we9
    public final boolean p0(View view) {
        return false;
    }

    @Override // gl7
    public final void run(long j) {
        this.b.t0(j);
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
    }
}
