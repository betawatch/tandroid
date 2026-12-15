// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class s47 {
    public v47 a;

    public s47(String str, int i, int i2) {
        if (str == null) {
            oad.f("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            ei6.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new u47(str, i, i2);
        } else {
            this.a = new v47(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s47) {
            return this.a.equals(((s47) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
