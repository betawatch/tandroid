// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag5 implements lt4, nd, lw7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ng5 b;

    public /* synthetic */ ag5(ng5 ng5Var, byte b) {
        this.a = b;
        this.b = ng5Var;
    }

    @Override // lt4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        ng5 ng5Var = this.b;
        switch (b) {
            case 1:
                ng5Var.s0();
                break;
            default:
                ng5Var.finishFragment();
                break;
        }
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        int i = pl.I0(d9dVar, false).d;
        ng5 ng5Var = this.b;
        ng5Var.n0 = i;
        b91 b91Var = ng5Var.G;
        if (b91Var != null) {
            b91Var.setPadding(0, 0, 0, i);
        }
        ng5Var.l0();
        ng5Var.j0();
        return d9d.b;
    }
}
