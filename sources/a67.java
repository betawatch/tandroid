// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class a67 {
    public d67 a;

    public a67(String str, int i, int i2) {
        if (str == null) {
            hed.f("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            vi6.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new c67(str, i, i2);
        } else {
            this.a = new d67(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a67) {
            return this.a.equals(((a67) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
