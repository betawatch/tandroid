// default package

import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p04 extends c24 {
    public final /* synthetic */ d24 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p04(d24 d24Var) {
        super(d24Var, 1);
        this.d = d24Var;
    }

    @Override // c24, p89
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.d.j0 = false;
        }
        super.a(recyclerView, i);
    }

    @Override // c24, p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        d24 d24Var = this.d;
        d04 d04Var = d24Var.U;
        d24Var.U(d04Var.H0());
        super.b(recyclerView, i, i2);
        h14 h14Var = d24Var.W;
        if (h14Var == null || d24Var.T.getAdapter() != h14Var) {
            return;
        }
        h14 h14Var2 = (h14) h14Var.y.b;
        if (h14Var2.J.c0.J || h14Var2.I) {
            return;
        }
        if (d04Var.M0() + 20 > h14Var.b()) {
            zq3 zq3Var = h14Var.y;
            Objects.requireNonNull(zq3Var);
            pm.h3(new mw3((Object) zq3Var, (byte) 8));
        }
    }
}
