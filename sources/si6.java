// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
