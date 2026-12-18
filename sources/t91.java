// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class t91 extends na {
    public w81 c;
    public f91 d;

    public final boolean equals(Object obj) {
        f91 f91Var;
        f91 f91Var2;
        w81 w81Var;
        w81 w81Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && t91.class == obj.getClass()) {
            t91 t91Var = (t91) obj;
            int i = this.a;
            if (i == t91Var.a) {
                if (i == 1 && (w81Var = this.c) != null && (w81Var2 = t91Var.c) != null) {
                    return w81Var.a == w81Var2.a;
                }
                if (i == 2 && (f91Var = this.d) != null && (f91Var2 = t91Var.d) != null) {
                    return Objects.equals(f91Var.a, f91Var2.a);
                }
            }
        }
        return false;
    }
}
