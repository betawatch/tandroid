// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ct7 {
    public final at7[] a;
    public final long b;

    public ct7(List list) {
        this((at7[]) list.toArray(new at7[0]));
    }

    public final ct7 a(at7... at7VarArr) {
        if (at7VarArr.length == 0) {
            return this;
        }
        String str = swc.a;
        at7[] at7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(at7VarArr2, at7VarArr2.length + at7VarArr.length);
        System.arraycopy(at7VarArr, 0, copyOf, at7VarArr2.length, at7VarArr.length);
        return new ct7(this.b, (at7[]) copyOf);
    }

    public final ct7 b(ct7 ct7Var) {
        return ct7Var == null ? this : a(ct7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ct7.class == obj.getClass()) {
            ct7 ct7Var = (ct7) obj;
            if (Arrays.equals(this.a, ct7Var.a) && this.b == ct7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return bgf.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        sb.append(j == -9223372036854775807L ? "" : jz6.m(j, ", presentationTimeUs="));
        return sb.toString();
    }

    public ct7(long j, at7... at7VarArr) {
        this.b = j;
        this.a = at7VarArr;
    }

    public ct7(at7... at7VarArr) {
        this(-9223372036854775807L, at7VarArr);
    }
}
