// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class p27 {
    public t27 a;

    public p27(String str, int i, int i2) {
        if (str == null) {
            h7d.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            of6.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new t27(str, i, i2);
            return;
        }
        s27 s27Var = new s27(str, i, i2);
        e75.b(i, i2, str);
        this.a = s27Var;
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
