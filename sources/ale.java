// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class ale {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (i7f.G == null) {
            i7f.G = new i7f((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", ht2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
