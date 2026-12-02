// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
