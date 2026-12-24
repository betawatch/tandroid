// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class m6f {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (o7g.I == null) {
            o7g.I = new o7g((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", ax2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
