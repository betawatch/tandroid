// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class klc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static klc c;
    public final yje a;

    public klc(yje yjeVar) {
        this.a = yjeVar;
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
