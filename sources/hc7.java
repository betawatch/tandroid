// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class hc7 implements wc7, xc7, ny2 {
    public final /* synthetic */ cd7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ hc7(cd7 cd7Var, int i, int i2) {
        this.a = cd7Var;
        this.b = i;
        this.c = i2;
    }

    @Override // xc7
    public final void a(px8 px8Var, ha7 ha7Var, List list) {
        cd7 cd7Var = this.a;
        px8Var.r0(list, cd7Var.f(ha7Var, px8Var, this.b), cd7Var.f(ha7Var, px8Var, this.c));
    }

    @Override // ny2
    public final void accept(Object obj) {
        cd7 cd7Var = this.a;
        ((ib7) cd7Var.a.get()).getClass();
        ad7 ad7Var = cd7Var.n;
        if (ad7Var != null) {
            ad7Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // wc7
    public final void g(px8 px8Var, ha7 ha7Var) {
        cd7 cd7Var = this.a;
        px8Var.P(cd7Var.f(ha7Var, px8Var, this.b), cd7Var.f(ha7Var, px8Var, this.c));
    }
}
