// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qb0 extends o43 {
    public final List a;
    public final sb0 b;
    public final a43 c;
    public final f43 d;
    public final tb0 e;
    public final List f;

    public qb0(List list, sb0 sb0Var, a43 a43Var, f43 f43Var, tb0 tb0Var, List list2) {
        this.a = list;
        this.b = sb0Var;
        this.c = a43Var;
        this.d = f43Var;
        this.e = tb0Var;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o43)) {
            return false;
        }
        o43 o43Var = (o43) obj;
        List list = this.a;
        if (list == null) {
            if (((qb0) o43Var).a != null) {
                return false;
            }
        } else if (!list.equals(((qb0) o43Var).a)) {
            return false;
        }
        sb0 sb0Var = this.b;
        if (sb0Var == null) {
            if (((qb0) o43Var).b != null) {
                return false;
            }
        } else if (!sb0Var.equals(((qb0) o43Var).b)) {
            return false;
        }
        a43 a43Var = this.c;
        if (a43Var == null) {
            if (((qb0) o43Var).c != null) {
                return false;
            }
        } else if (!a43Var.equals(((qb0) o43Var).c)) {
            return false;
        }
        f43 f43Var = this.d;
        if (f43Var == null) {
            if (((qb0) o43Var).d != null) {
                return false;
            }
        } else if (!f43Var.equals(((qb0) o43Var).d)) {
            return false;
        }
        qb0 qb0Var = (qb0) o43Var;
        return this.e.equals(qb0Var.e) && this.f.equals(qb0Var.f);
    }

    public final int hashCode() {
        List list = this.a;
        int hashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        sb0 sb0Var = this.b;
        int hashCode2 = (hashCode ^ (sb0Var == null ? 0 : sb0Var.hashCode())) * 1000003;
        a43 a43Var = this.c;
        int hashCode3 = (hashCode2 ^ (a43Var == null ? 0 : a43Var.hashCode())) * 1000003;
        f43 f43Var = this.d;
        return ((((hashCode3 ^ (f43Var != null ? f43Var.hashCode() : 0)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", profilingManagerInfo=" + this.d + ", signal=" + this.e + ", binaries=" + this.f + "}";
    }
}
