// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class c1f {
    public final s0f a;
    public final Integer b;

    public /* synthetic */ c1f(whb whbVar) {
        this.a = (s0f) whbVar.b;
        this.b = (Integer) whbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c1f)) {
            return false;
        }
        c1f c1fVar = (c1f) obj;
        return r0f.a(this.a, c1fVar.a) && r0f.a(this.b, c1fVar.b) && r0f.a(null, null) && r0f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
