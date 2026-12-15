// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class si6 {
    public final Uri a;
    public final String b;

    public si6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof si6)) {
            return false;
        }
        si6 si6Var = (si6) obj;
        return Objects.equals(this.a, si6Var.a) && Objects.equals(this.b, si6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public si6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
