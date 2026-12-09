// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class k47 {
    public o47 a;

    public k47(String str, int i, int i2) {
        if (str == null) {
            c9d.i("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            jh6.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new o47(str, i, i2);
            return;
        }
        n47 n47Var = new n47(str, i, i2);
        y85.b(i, i2, str);
        this.a = n47Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k47) {
            return this.a.equals(((k47) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
