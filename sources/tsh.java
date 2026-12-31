// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class tsh {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (bj5.I == null) {
            bj5.I = new bj5((byte) 16);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", os2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
