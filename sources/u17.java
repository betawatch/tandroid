// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
