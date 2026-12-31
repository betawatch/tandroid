// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf2 implements qi7, te, gb9, hb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ig2 b;

    public /* synthetic */ lf2(ig2 ig2Var, byte b) {
        this.a = b;
        this.b = ig2Var;
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        this.b.z0(i, view);
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        ig2 ig2Var = this.b;
        if (ig2Var.getParentActivity() != null) {
            vb9 adapter = ig2Var.c.getAdapter();
            eg2 eg2Var = ig2Var.a;
            if (adapter == eg2Var) {
                return ig2Var.p0(eg2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        ig2 ig2Var = this.b;
        switch (b) {
            case 1:
                ig2Var.F0();
                break;
            default:
                ig2Var.finishFragment();
                break;
        }
    }

    @Override // qi7
    public final void run(long j) {
        this.b.A0(j);
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }
}
