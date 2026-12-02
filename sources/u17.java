// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class u17 {
    public x17 a;

    public u17(String str, int i, int i2) {
        if (str == null) {
            u5d.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            te6.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new w17(str, i, i2);
        } else {
            this.a = new x17(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u17) {
            return this.a.equals(((u17) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
