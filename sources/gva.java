// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gva {
    public final long a;
    public final int b;

    public gva(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static gva a(int i, long j) {
        return new gva(j, i);
    }

    public static gva b(n57 n57Var) {
        if (n57Var == null) {
            return null;
        }
        a9c a9cVar = n57Var.k;
        return (a9cVar == null || !(a9cVar.isThreadMessage || n57Var.y3()) || n57Var.k.fwd_from == null) ? new gva(n57.E0(n57Var.k), n57Var.j1()) : new gva(n57Var.d1(), n57Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gva) {
            gva gvaVar = (gva) obj;
            if (gvaVar.a == this.a && gvaVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
