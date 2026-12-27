// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class tpg {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (vqh.I == null) {
            vqh.I = new vqh((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", sw2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
