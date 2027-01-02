// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qe2 implements bg7, te, p79, q79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nf2 b;

    public /* synthetic */ qe2(nf2 nf2Var, byte b) {
        this.a = b;
        this.b = nf2Var;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // q79
    public final boolean f(int i, View view) {
        nf2 nf2Var = this.b;
        if (nf2Var.getParentActivity() != null) {
            d89 adapter = nf2Var.c.getAdapter();
            jf2 jf2Var = nf2Var.a;
            if (adapter == jf2Var) {
                return nf2Var.p0(jf2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        this.b.A0(i, view);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        nf2 nf2Var = this.b;
        switch (b) {
            case 1:
                nf2Var.G0();
                break;
            default:
                nf2Var.finishFragment();
                break;
        }
    }

    @Override // bg7
    public final void run(long j) {
        this.b.B0(j);
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
