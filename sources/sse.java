// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class sse {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (oef.G == null) {
            oef.G = new oef((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", zu2.l(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
