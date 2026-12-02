// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
