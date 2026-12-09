// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class ere {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (edf.G == null) {
            edf.G = new edf((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", lu2.m(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
