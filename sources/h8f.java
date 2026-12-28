// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class h8f {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static h8f c;
    public final k4i a;

    public h8f(k4i k4iVar) {
        this.a = k4iVar;
    }

    public final boolean a(kc0 kc0Var) {
        if (TextUtils.isEmpty(kc0Var.c)) {
            return true;
        }
        long j = kc0Var.f + kc0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
