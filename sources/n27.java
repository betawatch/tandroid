// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class n27 {
    public q27 a;

    public n27(String str, int i, int i2) {
        if (str == null) {
            g7d.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            nf6.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new p27(str, i, i2);
        } else {
            this.a = new q27(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n27) {
            return this.a.equals(((n27) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
