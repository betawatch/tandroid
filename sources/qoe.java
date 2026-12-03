// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class qoe {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (qaf.G == null) {
            qaf.G = new qaf((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", zt2.m(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
