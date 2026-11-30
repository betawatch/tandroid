// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf2 implements mg7, ed, a99, b99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg2 b;

    public /* synthetic */ nf2(kg2 kg2Var, byte b) {
        this.a = b;
        this.b = kg2Var;
    }

    @Override // a99
    public final boolean C(View view) {
        return false;
    }

    @Override // a99
    public final void d(float f, float f2, int i, View view) {
        this.b.q0(i, view);
    }

    @Override // b99
    public final boolean e(int i, View view) {
        kg2 kg2Var = this.b;
        if (kg2Var.getParentActivity() != null) {
            r99 adapter = kg2Var.c.getAdapter();
            gg2 gg2Var = kg2Var.a;
            if (adapter == gg2Var) {
                return kg2Var.g0(gg2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // mg7
    public final void run(long j) {
        this.b.r0(j);
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        kg2 kg2Var = this.b;
        switch (b) {
            case 1:
                kg2Var.x0();
                break;
            default:
                kg2Var.finishFragment();
                break;
        }
    }

    @Override // a99
    public final void u(View view, float f, float f2) {
    }
}
