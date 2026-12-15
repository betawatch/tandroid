// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class ete {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (aff.G == null) {
            aff.G = new aff((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", zu2.l(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
