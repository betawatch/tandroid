// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class n6f {
    public final d6f a;
    public final Integer b;

    public /* synthetic */ n6f(hza hzaVar) {
        this.a = (d6f) hzaVar.b;
        this.b = (Integer) hzaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n6f)) {
            return false;
        }
        n6f n6fVar = (n6f) obj;
        return l6f.a(this.a, n6fVar.a) && l6f.a(this.b, n6fVar.b) && l6f.a(null, null) && l6f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
