// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class g37 {
    public k37 a;

    public g37(String str, int i, int i2) {
        if (str == null) {
            i8d.i("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            eg6.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new k37(str, i, i2);
            return;
        }
        j37 j37Var = new j37(str, i, i2);
        t75.b(i, i2, str);
        this.a = j37Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g37) {
            return this.a.equals(((g37) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
