// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
