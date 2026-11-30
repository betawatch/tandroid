// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ad6 {
    public final Uri a;
    public final String b;

    public ad6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ad6)) {
            return false;
        }
        ad6 ad6Var = (ad6) obj;
        return Objects.equals(this.a, ad6Var.a) && Objects.equals(this.b, ad6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public ad6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
