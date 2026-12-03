// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
