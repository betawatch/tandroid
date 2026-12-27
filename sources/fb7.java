// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fb7 {
    public ib7 a;

    public fb7(String str, int i, int i2) {
        if (str == null) {
            j9f.i("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            no6.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new hb7(str, i, i2);
        } else {
            this.a = new ib7(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fb7) {
            return this.a.equals(((fb7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
