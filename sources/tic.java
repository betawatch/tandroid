// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class tic {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static tic c;
    public final khe a;

    public tic(khe kheVar) {
        this.a = kheVar;
    }

    public final boolean a(fb0 fb0Var) {
        if (TextUtils.isEmpty(fb0Var.c)) {
            return true;
        }
        long j = fb0Var.f + fb0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
