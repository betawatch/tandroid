// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class rgh {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (dm5.I == null) {
            dm5.I = new dm5((byte) 16);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", du2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
