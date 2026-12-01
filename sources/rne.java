// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class rne {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (q9f.G == null) {
            q9f.G = new q9f((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", et2.m(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
