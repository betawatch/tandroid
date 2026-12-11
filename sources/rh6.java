// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rh6 {
    public final Uri a;
    public final String b;

    public rh6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rh6)) {
            return false;
        }
        rh6 rh6Var = (rh6) obj;
        return Objects.equals(this.a, rh6Var.a) && Objects.equals(this.b, rh6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public rh6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
