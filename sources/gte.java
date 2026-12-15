// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class gte {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (cff.G == null) {
            cff.G = new cff((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", zu2.l(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
