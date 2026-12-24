// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class kwe {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (kif.G == null) {
            kif.G = new kif((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", xu2.l(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
