// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i22 {
    public final int a;
    public final long b;

    public i22(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static i22 a(Object obj) {
        if (obj instanceof tu2) {
            return new i22(2, ((tu2) obj).a);
        }
        if (obj instanceof w8d) {
            return new i22(1, ((w8d) obj).id);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i22.class != obj.getClass()) {
            return false;
        }
        i22 i22Var = (i22) obj;
        return this.b == i22Var.b && this.a == i22Var.a;
    }

    public final int hashCode() {
        return Objects.hash(qm8.b(this.a), Long.valueOf(this.b));
    }
}
