// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r81 extends na {
    public u71 c;
    public e81 d;

    public final boolean equals(Object obj) {
        e81 e81Var;
        e81 e81Var2;
        u71 u71Var;
        u71 u71Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && r81.class == obj.getClass()) {
            r81 r81Var = (r81) obj;
            int i = this.a;
            if (i == r81Var.a) {
                if (i == 1 && (u71Var = this.c) != null && (u71Var2 = r81Var.c) != null) {
                    return u71Var.a == u71Var2.a;
                }
                if (i == 2 && (e81Var = this.d) != null && (e81Var2 = r81Var.d) != null) {
                    return Objects.equals(e81Var.a, e81Var2.a);
                }
            }
        }
        return false;
    }
}
