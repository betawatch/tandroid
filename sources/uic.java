// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class uic {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static uic c;
    public final khe a;

    public uic(khe kheVar) {
        this.a = kheVar;
    }

    public final boolean a(gb0 gb0Var) {
        if (TextUtils.isEmpty(gb0Var.c)) {
            return true;
        }
        long j = gb0Var.f + gb0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
