// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k47 {
    public final fv5 a;
    public final int b;
    public final long c;

    public k47(List list, int i, long j) {
        this.a = fv5.q(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k47)) {
            return false;
        }
        k47 k47Var = (k47) obj;
        return this.a.equals(k47Var.a) && this.b == k47Var.b && this.c == k47Var.c;
    }

    public final int hashCode() {
        return yuh.b(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
