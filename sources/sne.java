// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
