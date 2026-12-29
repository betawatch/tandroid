// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class gkh {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (fm5.I == null) {
            fm5.I = new fm5((byte) 16);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", eu2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
