// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj1 b;

    public /* synthetic */ hj1(nj1 nj1Var, byte b) {
        this.a = b;
        this.b = nj1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        nj1 nj1Var = this.b;
        switch (b) {
            case 0:
                nj1Var.h0(view);
                break;
            case 1:
                nj1Var.x.n(nj1Var.E != null, new ej1(nj1Var, (byte) 2), new o1(nj1Var, (byte) 11), 0);
                nj1Var.L.I(0);
                nj1Var.L.L(43);
                nj1Var.n.d();
                break;
            case 2:
                if (!nj1Var.l0) {
                    nj1Var.l0();
                    break;
                } else if (nj1Var.c0) {
                    nj1Var.c0 = false;
                    nj1Var.n0();
                    break;
                }
                break;
            default:
                if (!nj1Var.c0) {
                    nj1Var.c0 = true;
                    nj1Var.n0();
                    break;
                }
                break;
        }
    }
}
