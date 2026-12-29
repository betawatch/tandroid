// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class f67 {
    public j67 a;

    public f67(String str, int i, int i2) {
        if (str == null) {
            i3g.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            ej6.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new j67(str, i, i2);
            return;
        }
        i67 i67Var = new i67(str, i, i2);
        gb5.b(i, i2, str);
        this.a = i67Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f67) {
            return this.a.equals(((f67) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
