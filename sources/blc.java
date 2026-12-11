// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class blc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static blc c;
    public final rje a;

    public blc(rje rjeVar) {
        this.a = rjeVar;
    }

    public final boolean a(qb0 qb0Var) {
        if (TextUtils.isEmpty(qb0Var.c)) {
            return true;
        }
        long j = qb0Var.f + qb0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
