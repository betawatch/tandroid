// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class gqc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static gqc c;
    public final gpe a;

    public gqc(gpe gpeVar) {
        this.a = gpeVar;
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
