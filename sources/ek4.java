// default package

import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ek4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(cz5 cz5Var, boolean z) {
        rw5 rw5Var = (rw5) this.d;
        if (((cz5) this.c) != cz5Var) {
            pm.r(rw5Var);
            this.c = cz5Var;
            if (z) {
                ((owf) this.b).a(cz5Var);
            }
            if (cz5Var == cz5.b || cz5Var == cz5.c) {
                pm.i3(rw5Var, this.a);
            }
        }
    }
}
