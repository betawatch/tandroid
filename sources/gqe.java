// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class gqe {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (fcf.G == null) {
            fcf.G = new fcf((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", zt2.m(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
