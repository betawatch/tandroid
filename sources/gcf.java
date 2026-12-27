// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gcf {
    public final gq a;
    public final hg4 b;

    public /* synthetic */ gcf(gq gqVar, hg4 hg4Var) {
        this.a = gqVar;
        this.b = hg4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gcf)) {
            return false;
        }
        gcf gcfVar = (gcf) obj;
        return m1h.a(this.a, gcfVar.a) && m1h.a(this.b, gcfVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        ts4 ts4Var = new ts4(this);
        ts4Var.d(this.a, "key");
        ts4Var.d(this.b, "feature");
        return ts4Var.toString();
    }
}
