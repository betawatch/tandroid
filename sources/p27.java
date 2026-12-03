// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class p27 {
    public s27 a;

    public p27(String str, int i, int i2) {
        if (str == null) {
            h7d.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            pf6.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new r27(str, i, i2);
        } else {
            this.a = new s27(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p27) {
            return this.a.equals(((p27) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
