// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class cf6 {
    public final Uri a;
    public final String b;

    public cf6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cf6)) {
            return false;
        }
        cf6 cf6Var = (cf6) obj;
        return Objects.equals(this.a, cf6Var.a) && Objects.equals(this.b, cf6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public cf6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
