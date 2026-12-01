// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ecd {
    public final go a;
    public final ha4 b;

    public /* synthetic */ ecd(go goVar, ha4 ha4Var) {
        this.a = goVar;
        this.b = ha4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ecd)) {
            return false;
        }
        ecd ecdVar = (ecd) obj;
        return r0f.a(this.a, ecdVar.a) && r0f.a(this.b, ecdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        ap4 ap4Var = new ap4(this);
        ap4Var.a(this.a, "key");
        ap4Var.a(this.b, "feature");
        return ap4Var.toString();
    }
}
