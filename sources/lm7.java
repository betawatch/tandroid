// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lm7 {
    public final jm7[] a;
    public final long b;

    public lm7(List list) {
        this((jm7[]) list.toArray(new jm7[0]));
    }

    public final lm7 a(jm7... jm7VarArr) {
        if (jm7VarArr.length == 0) {
            return this;
        }
        String str = pmc.a;
        jm7[] jm7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(jm7VarArr2, jm7VarArr2.length + jm7VarArr.length);
        System.arraycopy(jm7VarArr, 0, copyOf, jm7VarArr2.length, jm7VarArr.length);
        return new lm7(this.b, (jm7[]) copyOf);
    }

    public final lm7 b(lm7 lm7Var) {
        return lm7Var == null ? this : a(lm7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lm7.class == obj.getClass()) {
            lm7 lm7Var = (lm7) obj;
            if (Arrays.equals(this.a, lm7Var.a) && this.b == lm7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return f4f.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        sb.append(j == -9223372036854775807L ? "" : e37.n(j, ", presentationTimeUs="));
        return sb.toString();
    }

    public lm7(long j, jm7... jm7VarArr) {
        this.b = j;
        this.a = jm7VarArr;
    }

    public lm7(jm7... jm7VarArr) {
        this(-9223372036854775807L, jm7VarArr);
    }
}
