// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class a37 {
    public e37 a;

    public a37(String str, int i, int i2) {
        if (str == null) {
            b8d.i("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            zf6.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new e37(str, i, i2);
            return;
        }
        d37 d37Var = new d37(str, i, i2);
        n75.b(i, i2, str);
        this.a = d37Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a37) {
            return this.a.equals(((a37) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
