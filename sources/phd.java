// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class phd {
    public final hp a;
    public final yb4 b;

    public /* synthetic */ phd(hp hpVar, yb4 yb4Var) {
        this.a = hpVar;
        this.b = yb4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof phd)) {
            return false;
        }
        phd phdVar = (phd) obj;
        return l6f.a(this.a, phdVar.a) && l6f.a(this.b, phdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        yt4 yt4Var = new yt4(this);
        yt4Var.e(this.a, "key");
        yt4Var.e(this.b, "feature");
        return yt4Var.toString();
    }
}
