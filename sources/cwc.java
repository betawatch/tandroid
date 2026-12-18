// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cwc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static cwc c;
    public final bt7 a;

    public cwc(bt7 bt7Var) {
        this.a = bt7Var;
    }

    public final boolean a(cc0 cc0Var) {
        if (TextUtils.isEmpty(cc0Var.c)) {
            return true;
        }
        long j = cc0Var.f + cc0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
