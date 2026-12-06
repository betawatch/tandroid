// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class lqe {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (lcf.G == null) {
            lcf.G = new lcf((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", gu2.m(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
