// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pi6 {
    public final Uri a;
    public final String b;

    public pi6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pi6)) {
            return false;
        }
        pi6 pi6Var = (pi6) obj;
        return Objects.equals(this.a, pi6Var.a) && Objects.equals(this.b, pi6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public pi6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
