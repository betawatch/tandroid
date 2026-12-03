// default package

import android.net.Uri;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nw6 {
    public static final String b;
    public final Uri a;

    static {
        String str = gic.a;
        b = "0";
    }

    public nw6(fj4 fj4Var) {
        this.a = (Uri) fj4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof nw6) && this.a.equals(((nw6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
