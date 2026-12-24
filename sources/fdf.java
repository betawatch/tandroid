// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fdf {
    public static volatile fdf a;
    public static volatile fdf b;
    public static final fdf c;

    static {
        fdf fdfVar = new fdf();
        Map map = Collections.EMPTY_MAP;
        c = fdfVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (fdf.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
