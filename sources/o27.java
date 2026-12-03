// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class o27 {
    public s27 a;

    public o27(String str, int i, int i2) {
        if (str == null) {
            g7d.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            nf6.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new s27(str, i, i2);
            return;
        }
        r27 r27Var = new r27(str, i, i2);
        d75.b(i, i2, str);
        this.a = r27Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o27) {
            return this.a.equals(((o27) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
