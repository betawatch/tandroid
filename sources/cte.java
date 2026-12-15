// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class cte {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (yef.G == null) {
            yef.G = new yef((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", zu2.l(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
