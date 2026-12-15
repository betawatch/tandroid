// default package

import android.net.Uri;
import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ni6 {
    public final Uri a;
    public final String b;

    public ni6(Uri uri) {
        this(uri, uri.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ni6)) {
            return false;
        }
        ni6 ni6Var = (ni6) obj;
        return Objects.equals(this.a, ni6Var.a) && Objects.equals(this.b, ni6Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public ni6(Uri uri, String str) {
        this.a = uri;
        this.b = str;
    }
}
