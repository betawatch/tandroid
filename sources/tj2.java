// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj2 implements ys7, we, jo9, ko9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk2 b;

    public /* synthetic */ tj2(qk2 qk2Var, byte b) {
        this.a = b;
        this.b = qk2Var;
    }

    @Override // jo9
    public final boolean G(View view) {
        return false;
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        qk2 qk2Var = this.b;
        if (qk2Var.getParentActivity() != null) {
            zo9 adapter = qk2Var.c.getAdapter();
            mk2 mk2Var = qk2Var.a;
            if (adapter == mk2Var) {
                return qk2Var.p0(mk2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // jo9
    public final void f(float f, float f2, int i, View view) {
        this.b.A0(i, view);
    }

    @Override // ys7
    public final void run(long j) {
        this.b.B0(j);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        qk2 qk2Var = this.b;
        switch (b) {
            case 1:
                qk2Var.G0();
                break;
            default:
                qk2Var.finishFragment();
                break;
        }
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
    }
}
