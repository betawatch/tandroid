// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gxc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static gxc c;
    public final zt7 a;

    public gxc(zt7 zt7Var) {
        this.a = zt7Var;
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
