// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fp6 {
    public final Uri a;
    public final String b;

    public fp6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fp6)) {
            return false;
        }
        fp6 fp6Var = (fp6) obj;
        return Objects.equals(this.a, fp6Var.a) && Objects.equals(this.b, fp6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public fp6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
