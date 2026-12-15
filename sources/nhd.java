// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class nhd {
    public final hp a;
    public final yb4 b;

    public /* synthetic */ nhd(hp hpVar, yb4 yb4Var) {
        this.a = hpVar;
        this.b = yb4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nhd)) {
            return false;
        }
        nhd nhdVar = (nhd) obj;
        return j6f.a(this.a, nhdVar.a) && j6f.a(this.b, nhdVar.b);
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
