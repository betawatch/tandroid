// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class jog {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (gph.I == null) {
            gph.I = new gph((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", rw2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
