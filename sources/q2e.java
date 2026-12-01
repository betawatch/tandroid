// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class q2e {
    public final uff a;
    public final Boolean b;
    public final vmf c;

    public /* synthetic */ q2e(mxd mxdVar) {
        this.a = (uff) mxdVar.b;
        this.b = (Boolean) mxdVar.c;
        this.c = (vmf) mxdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q2e)) {
            return false;
        }
        q2e q2eVar = (q2e) obj;
        return r0f.a(this.a, q2eVar.a) && r0f.a(this.b, q2eVar.b) && r0f.a(null, null) && r0f.a(this.c, q2eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
