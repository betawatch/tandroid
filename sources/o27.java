// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class o27 {
    public r27 a;

    public o27(String str, int i, int i2) {
        if (str == null) {
            h7d.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            of6.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new q27(str, i, i2);
        } else {
            this.a = new r27(str, i, i2);
        }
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
