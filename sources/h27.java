// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class h27 {
    public k27 a;

    public h27(String str, int i, int i2) {
        if (str == null) {
            scg.i("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            qf6.j("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new j27(str, i, i2);
        } else {
            this.a = new k27(str, i, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h27) {
            return this.a.equals(((h27) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
