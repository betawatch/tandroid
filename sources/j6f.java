// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class j6f {
    public final z5f a;
    public final Integer b;

    public /* synthetic */ j6f(eza ezaVar) {
        this.a = (z5f) ezaVar.b;
        this.b = (Integer) ezaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j6f)) {
            return false;
        }
        j6f j6fVar = (j6f) obj;
        return h6f.a(this.a, j6fVar.a) && h6f.a(this.b, j6fVar.b) && h6f.a(null, null) && h6f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
