// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qi6 {
    public final Uri a;
    public final String b;

    public qi6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qi6)) {
            return false;
        }
        qi6 qi6Var = (qi6) obj;
        return Objects.equals(this.a, qi6Var.a) && Objects.equals(this.b, qi6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public qi6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
