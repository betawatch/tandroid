// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ckf {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static ckf c;
    public final jri a;

    public ckf(jri jriVar) {
        this.a = jriVar;
    }

    public final boolean a(fc0 fc0Var) {
        if (TextUtils.isEmpty(fc0Var.c)) {
            return true;
        }
        long j = fc0Var.f + fc0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
