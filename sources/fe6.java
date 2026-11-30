// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fe6 {
    public final Uri a;
    public final String b;

    public fe6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fe6)) {
            return false;
        }
        fe6 fe6Var = (fe6) obj;
        return Objects.equals(this.a, fe6Var.a) && Objects.equals(this.b, fe6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public fe6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
