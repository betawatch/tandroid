// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
