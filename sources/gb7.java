// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gb7 {
    public kb7 a;

    public gb7(String str, int i, int i2) {
        if (str == null) {
            j9f.i("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            no6.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new kb7(str, i, i2);
            return;
        }
        jb7 jb7Var = new jb7(str, i, i2);
        gf5.b(i, i2, str);
        this.a = jb7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gb7) {
            return this.a.equals(((gb7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
