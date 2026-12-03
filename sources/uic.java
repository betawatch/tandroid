// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class uic {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static uic c;
    public final lhe a;

    public uic(lhe lheVar) {
        this.a = lheVar;
    }

    public final boolean a(fb0 fb0Var) {
        if (TextUtils.isEmpty(fb0Var.c)) {
            return true;
        }
        long j = fb0Var.f + fb0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
