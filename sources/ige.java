// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ige {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static ige c;
    public final vt7 a;

    public ige(vt7 vt7Var) {
        this.a = vt7Var;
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
