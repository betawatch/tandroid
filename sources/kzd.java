// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kzd {
    public final h3f a;
    public final Boolean b;
    public final s7f c;

    public /* synthetic */ kzd(mxd mxdVar) {
        this.a = (h3f) mxdVar.b;
        this.b = (Boolean) mxdVar.c;
        this.c = (s7f) mxdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kzd)) {
            return false;
        }
        kzd kzdVar = (kzd) obj;
        return r0f.a(this.a, kzdVar.a) && r0f.a(this.b, kzdVar.b) && r0f.a(null, null) && r0f.a(this.c, kzdVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
