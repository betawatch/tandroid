// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class df6 {
    public final Uri a;
    public final String b;

    public df6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof df6)) {
            return false;
        }
        df6 df6Var = (df6) obj;
        return Objects.equals(this.a, df6Var.a) && Objects.equals(this.b, df6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public df6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
