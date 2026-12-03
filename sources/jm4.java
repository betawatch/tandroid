// default package

import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jm4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(n16 n16Var, boolean z) {
        qc5 qc5Var = (qc5) this.d;
        if (((n16) this.c) != n16Var) {
            ol.r(qc5Var);
            this.c = n16Var;
            if (z) {
                ((l9d) this.b).a(n16Var);
            }
            if (n16Var == n16.b || n16Var == n16.c) {
                ol.e3(qc5Var, this.a);
            }
        }
    }
}
