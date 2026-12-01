// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class b81 extends ja {
    public f71 c;
    public o71 d;

    public final boolean equals(Object obj) {
        o71 o71Var;
        o71 o71Var2;
        f71 f71Var;
        f71 f71Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && b81.class == obj.getClass()) {
            b81 b81Var = (b81) obj;
            int i = this.a;
            if (i == b81Var.a) {
                if (i == 1 && (f71Var = this.c) != null && (f71Var2 = b81Var.c) != null) {
                    return f71Var.a == f71Var2.a;
                }
                if (i == 2 && (o71Var = this.d) != null && (o71Var2 = b81Var.d) != null) {
                    return Objects.equals(o71Var.a, o71Var2.a);
                }
            }
        }
        return false;
    }
}
