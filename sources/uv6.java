// default package

import android.net.Uri;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class uv6 {
    public static final String b;
    public final Uri a;

    static {
        String str = mhc.a;
        b = "0";
    }

    public uv6(li4 li4Var) {
        this.a = (Uri) li4Var.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof uv6) && this.a.equals(((uv6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
