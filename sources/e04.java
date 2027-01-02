// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e04 extends mq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ d24 d;

    public /* synthetic */ e04(d24 d24Var, byte b) {
        this.c = b;
        this.d = d24Var;
    }

    @Override // mq
    public final int i(int i) {
        byte b = this.c;
        d24 d24Var = this.d;
        switch (b) {
            case 0:
                z14 z14Var = d24Var.D0;
                d89 adapter = d24Var.H0.getAdapter();
                w14 w14Var = d24Var.C0;
                if (adapter != w14Var) {
                    if (i == z14Var.y || !(z14Var.r.get(i) == null || (z14Var.r.get(i) instanceof dsb))) {
                        return w14Var.d;
                    }
                    return 1;
                }
                if (i == 0) {
                    return w14Var.d;
                }
                if (i == w14Var.s || !(w14Var.h.get(i) == null || (w14Var.h.get(i) instanceof dsb))) {
                    return w14Var.d;
                }
                return 1;
            default:
                u04 u04Var = d24Var.V;
                d04 d04Var = d24Var.U;
                d89 adapter2 = d24Var.T.getAdapter();
                h14 h14Var = d24Var.W;
                if (adapter2 == h14Var) {
                    int d = h14Var.d(i);
                    if (d == 1 || d == 3 || d == 2 || d == 4 || d == 5) {
                        return d04Var.J;
                    }
                    return 1;
                }
                if ((d24Var.h0 && i == 0) || i == u04Var.d || i == u04Var.c || i == u04Var.f || u04Var.r.indexOfKey(i) >= 0 || u04Var.w.indexOfKey(i) >= 0) {
                    return d04Var.J;
                }
                return 1;
        }
    }
}
