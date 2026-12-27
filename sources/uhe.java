// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class uhe {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static uhe c;
    public final ju7 a;

    public uhe(ju7 ju7Var) {
        this.a = ju7Var;
    }

    public final boolean a(ad0 ad0Var) {
        if (TextUtils.isEmpty(ad0Var.c)) {
            return true;
        }
        long j = ad0Var.f + ad0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
