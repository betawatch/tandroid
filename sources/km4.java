// default package

import java.io.Serializable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class km4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(p16 p16Var, boolean z) {
        sc5 sc5Var = (sc5) this.d;
        if (((p16) this.c) != p16Var) {
            pl.r(sc5Var);
            this.c = p16Var;
            if (z) {
                ((l9d) this.b).a(p16Var);
            }
            if (p16Var == p16.b || p16Var == p16.c) {
                pl.f3(sc5Var, this.a);
            }
        }
    }
}
