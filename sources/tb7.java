// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tb7 {
    public wb7 a;

    public tb7(String str, int i, int i2) {
        if (str == null) {
            yaf.i("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            po6.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new vb7(str, i, i2);
        } else {
            this.a = new wb7(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tb7) {
            return this.a.equals(((tb7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
