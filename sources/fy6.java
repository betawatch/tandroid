// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fy6 {
    public final xp5 a;
    public final int b;
    public final long c;

    public fy6(List list, int i, long j) {
        this.a = xp5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fy6)) {
            return false;
        }
        fy6 fy6Var = (fy6) obj;
        return this.a.equals(fy6Var.a) && this.b == fy6Var.b && this.c == fy6Var.c;
    }

    public final int hashCode() {
        return vd4.h(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
