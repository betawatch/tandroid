// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n81 extends ka {
    public r71 c;
    public a81 d;

    public final boolean equals(Object obj) {
        a81 a81Var;
        a81 a81Var2;
        r71 r71Var;
        r71 r71Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && n81.class == obj.getClass()) {
            n81 n81Var = (n81) obj;
            int i = this.a;
            if (i == n81Var.a) {
                if (i == 1 && (r71Var = this.c) != null && (r71Var2 = n81Var.c) != null) {
                    return r71Var.a == r71Var2.a;
                }
                if (i == 2 && (a81Var = this.d) != null && (a81Var2 = n81Var.d) != null) {
                    return Objects.equals(a81Var.a, a81Var2.a);
                }
            }
        }
        return false;
    }
}
