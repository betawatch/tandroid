// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class v47 {
    public y47 a;

    public v47(String str, int i, int i2) {
        if (str == null) {
            xad.f("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            gi6.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new x47(str, i, i2);
        } else {
            this.a = new y47(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v47) {
            return this.a.equals(((v47) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
