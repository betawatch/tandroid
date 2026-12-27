// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class aa7 {
    public final t06 a;
    public final int b;
    public final long c;

    public aa7(List list, int i, long j) {
        this.a = t06.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aa7)) {
            return false;
        }
        aa7 aa7Var = (aa7) obj;
        return this.a.equals(aa7Var.a) && this.b == aa7Var.b && this.c == aa7Var.c;
    }

    public final int hashCode() {
        return q0h.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
