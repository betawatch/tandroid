// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ma1 extends na {
    public p91 c;
    public z91 d;

    public final boolean equals(Object obj) {
        z91 z91Var;
        z91 z91Var2;
        p91 p91Var;
        p91 p91Var2;
        if (this == obj) {
            return true;
        }
        if (obj != null && ma1.class == obj.getClass()) {
            ma1 ma1Var = (ma1) obj;
            int i = this.a;
            if (i == ma1Var.a) {
                if (i == 1 && (p91Var = this.c) != null && (p91Var2 = ma1Var.c) != null) {
                    return p91Var.a == p91Var2.a;
                }
                if (i == 2 && (z91Var = this.d) != null && (z91Var2 = ma1Var.d) != null) {
                    return Objects.equals(z91Var.a, z91Var2.a);
                }
            }
        }
        return false;
    }
}
