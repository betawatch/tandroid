// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class oyc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static oyc c;
    public final nu7 a;

    public oyc(nu7 nu7Var) {
        this.a = nu7Var;
    }

    public final boolean a(cd0 cd0Var) {
        if (TextUtils.isEmpty(cd0Var.c)) {
            return true;
        }
        long j = cd0Var.f + cd0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
