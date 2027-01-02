// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ud6 {
    public final Uri a;
    public final String b;

    public ud6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ud6)) {
            return false;
        }
        ud6 ud6Var = (ud6) obj;
        return Objects.equals(this.a, ud6Var.a) && Objects.equals(this.b, ud6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public ud6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
