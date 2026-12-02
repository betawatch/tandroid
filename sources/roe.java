// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class roe {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (raf.G == null) {
            raf.G = new raf((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", wt2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
