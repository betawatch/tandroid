// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class e67 {
    public h67 a;

    public e67(String str, int i, int i2) {
        if (str == null) {
            i3g.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            ej6.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new g67(str, i, i2);
        } else {
            this.a = new h67(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e67) {
            return this.a.equals(((e67) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
