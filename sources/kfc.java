// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kfc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static kfc c;
    public final pde a;

    public kfc(pde pdeVar) {
        this.a = pdeVar;
    }

    public final boolean a(ia0 ia0Var) {
        if (TextUtils.isEmpty(ia0Var.c)) {
            return true;
        }
        long j = ia0Var.f + ia0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
