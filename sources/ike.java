// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class ike {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (w6f.G == null) {
            w6f.G = new w6f((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", ks2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
