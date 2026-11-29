// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class p07 {
    public t07 a;

    public p07(String str, int i, int i2) {
        if (str == null) {
            w3d.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            no5.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new t07(str, i, i2);
            return;
        }
        s07 s07Var = new s07(str, i, i2);
        e55.b(i, i2, str);
        this.a = s07Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p07) {
            return this.a.equals(((p07) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
