// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class qoe {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (qaf.G == null) {
            qaf.G = new qaf((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", wt2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
