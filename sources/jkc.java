// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jkc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static jkc c;
    public final aje a;

    public jkc(aje ajeVar) {
        this.a = ajeVar;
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
