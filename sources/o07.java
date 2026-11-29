// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class o07 {
    public r07 a;

    public o07(String str, int i, int i2) {
        if (str == null) {
            w3d.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            no5.i("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new q07(str, i, i2);
        } else {
            this.a = new r07(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o07) {
            return this.a.equals(((o07) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
