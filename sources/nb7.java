// default package

import android.os.Build;
import android.text.TextUtils;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nb7 {
    public rb7 a;

    public nb7(String str, int i, int i2) {
        if (str == null) {
            pod.j("package shouldn't be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            to6.k("packageName should be nonempty");
            throw null;
        }
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new rb7(str, i, i2);
            return;
        }
        qb7 qb7Var = new qb7(str, i, i2);
        mf5.b(i, i2, str);
        this.a = qb7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nb7) {
            return this.a.equals(((nb7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
