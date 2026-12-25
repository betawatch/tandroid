// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class e5f {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (f6g.I == null) {
            f6g.I = new f6g((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", yw2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
