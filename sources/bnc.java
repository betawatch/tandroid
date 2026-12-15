// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bnc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static bnc c;
    public final ule a;

    public bnc(ule uleVar) {
        this.a = uleVar;
    }

    public final boolean a(rb0 rb0Var) {
        if (TextUtils.isEmpty(rb0Var.c)) {
            return true;
        }
        long j = rb0Var.f + rb0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
