// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oa7 {
    public ra7 a;

    public oa7(String str, int i, int i2) {
        if (str == null) {
            ild.c("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            nn6.k("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new qa7(str, i, i2);
        } else {
            this.a = new ra7(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof oa7) {
            return this.a.equals(((oa7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
