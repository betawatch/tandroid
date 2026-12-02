// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class fcd {
    public final go a;
    public final ga4 b;

    public /* synthetic */ fcd(go goVar, ga4 ga4Var) {
        this.a = goVar;
        this.b = ga4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fcd)) {
            return false;
        }
        fcd fcdVar = (fcd) obj;
        return s0f.a(this.a, fcdVar.a) && s0f.a(this.b, fcdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        zo4 zo4Var = new zo4(this);
        zo4Var.a(this.a, "key");
        zo4Var.a(this.b, "feature");
        return zo4Var.toString();
    }
}
