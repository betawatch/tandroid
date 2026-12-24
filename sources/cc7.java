// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cc7 {
    public gc7 a;

    public cc7(String str, int i, int i2) {
        if (str == null) {
            uod.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            wo6.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new gc7(str, i, i2);
            return;
        }
        fc7 fc7Var = new fc7(str, i, i2);
        qf5.b(i, i2, str);
        this.a = fc7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cc7) {
            return this.a.equals(((cc7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
