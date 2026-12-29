// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nj6 {
    public final Uri a;
    public final String b;

    public nj6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nj6)) {
            return false;
        }
        nj6 nj6Var = (nj6) obj;
        return Objects.equals(this.a, nj6Var.a) && Objects.equals(this.b, nj6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public nj6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
