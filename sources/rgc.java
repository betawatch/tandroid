// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rgc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static rgc c;
    public final jfe a;

    public rgc(jfe jfeVar) {
        this.a = jfeVar;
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
