// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class a67 {
    public d67 a;

    public a67(String str, int i, int i2) {
        if (str == null) {
            hed.e("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            vi6.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new c67(str, i, i2);
        } else {
            this.a = new d67(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a67) {
            return this.a.equals(((a67) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
