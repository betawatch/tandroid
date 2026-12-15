// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gnc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static gnc c;
    public final yle a;

    public gnc(yle yleVar) {
        this.a = yleVar;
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
