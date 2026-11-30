// default package

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hv6 {
    public static final hv6 d = new hv6(new cn3((byte) 17, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = egc.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public hv6(cn3 cn3Var) {
        this.a = (Uri) cn3Var.b;
        this.b = (String) cn3Var.c;
        this.c = (Bundle) cn3Var.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hv6)) {
            return false;
        }
        hv6 hv6Var = (hv6) obj;
        if (Objects.equals(this.a, hv6Var.a) && Objects.equals(this.b, hv6Var.b)) {
            if ((this.c == null) == (hv6Var.c == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Uri uri = this.a;
        int hashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        String str = this.b;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.c != null ? 1 : 0);
    }
}
