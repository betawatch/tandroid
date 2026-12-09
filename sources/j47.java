// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class j47 {
    public m47 a;

    public j47(String str, int i, int i2) {
        if (str == null) {
            c9d.i("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            jh6.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new l47(str, i, i2);
        } else {
            this.a = new m47(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j47) {
            return this.a.equals(((j47) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
