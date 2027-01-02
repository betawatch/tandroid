// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sg5 {
    public final long a;
    public final int b;

    public sg5(a9c a9cVar) {
        long E0 = n57.E0(a9cVar);
        int i = a9cVar.id;
        this.a = E0;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sg5.class == obj.getClass()) {
            sg5 sg5Var = (sg5) obj;
            if (this.a == sg5Var.a && this.b == sg5Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
