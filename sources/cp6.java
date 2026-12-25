// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cp6 {
    public final Uri a;
    public final String b;

    public cp6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp6)) {
            return false;
        }
        cp6 cp6Var = (cp6) obj;
        return Objects.equals(this.a, cp6Var.a) && Objects.equals(this.b, cp6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public cp6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
