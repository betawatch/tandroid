// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hm7 {
    public final fm7[] a;
    public final long b;

    public hm7(List list) {
        this((fm7[]) list.toArray(new fm7[0]));
    }

    public final hm7 a(fm7... fm7VarArr) {
        if (fm7VarArr.length == 0) {
            return this;
        }
        String str = gmc.a;
        fm7[] fm7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(fm7VarArr2, fm7VarArr2.length + fm7VarArr.length);
        System.arraycopy(fm7VarArr, 0, copyOf, fm7VarArr2.length, fm7VarArr.length);
        return new hm7(this.b, (fm7[]) copyOf);
    }

    public final hm7 b(hm7 hm7Var) {
        return hm7Var == null ? this : a(hm7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hm7.class == obj.getClass()) {
            hm7 hm7Var = (hm7) obj;
            if (Arrays.equals(this.a, hm7Var.a) && this.b == hm7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return t3f.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        sb.append(j == -9223372036854775807L ? "" : a37.n(j, ", presentationTimeUs="));
        return sb.toString();
    }

    public hm7(long j, fm7... fm7VarArr) {
        this.b = j;
        this.a = fm7VarArr;
    }

    public hm7(fm7... fm7VarArr) {
        this(-9223372036854775807L, fm7VarArr);
    }
}
