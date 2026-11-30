// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class ome {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (o8f.G == null) {
            o8f.G = new o8f((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", ls2.m(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
