// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class kwe {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (lif.G == null) {
            lif.G = new lif((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", xu2.l(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
