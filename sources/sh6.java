// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sh6 {
    public final Uri a;
    public final String b;

    public sh6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh6)) {
            return false;
        }
        sh6 sh6Var = (sh6) obj;
        return Objects.equals(this.a, sh6Var.a) && Objects.equals(this.b, sh6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public sh6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
