// default package

import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class a50 {
    public final is4 a;
    public final hv5 b;
    public final y4c c;
    public final f77 d;

    public a50(yja yjaVar) {
        this.a = (is4) yjaVar.b;
        this.b = (hv5) yjaVar.c;
        this.c = (y4c) yjaVar.d;
        this.d = (f77) yjaVar.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a50)) {
            return false;
        }
        a50 a50Var = (a50) obj;
        return this.a.equals(a50Var.a) && Objects.equals(this.b, a50Var.b) && this.c.equals(a50Var.c) && Objects.equals(this.d, a50Var.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 961;
        hv5 hv5Var = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (hv5Var == null ? 0 : hv5Var.hashCode())) * 31)) * 31;
        f77 f77Var = this.d;
        return hashCode2 + (f77Var != null ? f77Var.hashCode() : 0);
    }
}
