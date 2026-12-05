// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lk7 {
    public final jk7[] a;
    public final long b;

    public lk7(List list) {
        this((jk7[]) list.toArray(new jk7[0]));
    }

    public final lk7 a(jk7... jk7VarArr) {
        if (jk7VarArr.length == 0) {
            return this;
        }
        String str = wjc.a;
        jk7[] jk7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(jk7VarArr2, jk7VarArr2.length + jk7VarArr.length);
        System.arraycopy(jk7VarArr, 0, copyOf, jk7VarArr2.length, jk7VarArr.length);
        return new lk7(this.b, (jk7[]) copyOf);
    }

    public final lk7 b(lk7 lk7Var) {
        return lk7Var == null ? this : a(lk7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lk7.class == obj.getClass()) {
            lk7 lk7Var = (lk7) obj;
            if (Arrays.equals(this.a, lk7Var.a) && this.b == lk7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return h1f.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        sb.append(j == -9223372036854775807L ? "" : wx6.n(j, ", presentationTimeUs="));
        return sb.toString();
    }

    public lk7(long j, jk7... jk7VarArr) {
        this.b = j;
        this.a = jk7VarArr;
    }

    public lk7(jk7... jk7VarArr) {
        this(-9223372036854775807L, jk7VarArr);
    }
}
