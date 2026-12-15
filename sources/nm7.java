// default package

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nm7 {
    public final lm7[] a;
    public final long b;

    public nm7(List list) {
        this((lm7[]) list.toArray(new lm7[0]));
    }

    public final nm7 a(lm7... lm7VarArr) {
        if (lm7VarArr.length == 0) {
            return this;
        }
        String str = smc.a;
        lm7[] lm7VarArr2 = this.a;
        Object[] copyOf = Arrays.copyOf(lm7VarArr2, lm7VarArr2.length + lm7VarArr.length);
        System.arraycopy(lm7VarArr, 0, copyOf, lm7VarArr2.length, lm7VarArr.length);
        return new nm7(this.b, (lm7[]) copyOf);
    }

    public final nm7 b(nm7 nm7Var) {
        return nm7Var == null ? this : a(nm7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nm7.class == obj.getClass()) {
            nm7 nm7Var = (nm7) obj;
            if (Arrays.equals(this.a, nm7Var.a) && this.b == nm7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return h4f.b(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        sb.append(j == -9223372036854775807L ? "" : g37.n(j, ", presentationTimeUs="));
        return sb.toString();
    }

    public nm7(long j, lm7... lm7VarArr) {
        this.b = j;
        this.a = lm7VarArr;
    }

    public nm7(lm7... lm7VarArr) {
        this(-9223372036854775807L, lm7VarArr);
    }
}
