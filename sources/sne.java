// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class sne {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (r9f.G == null) {
            r9f.G = new r9f((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", et2.m(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
