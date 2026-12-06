// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ng6 {
    public final Uri a;
    public final String b;

    public ng6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ng6)) {
            return false;
        }
        ng6 ng6Var = (ng6) obj;
        return Objects.equals(this.a, ng6Var.a) && Objects.equals(this.b, ng6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public ng6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
