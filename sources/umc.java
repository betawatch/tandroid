// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class umc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static umc c;
    public final kle a;

    public umc(kle kleVar) {
        this.a = kleVar;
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
