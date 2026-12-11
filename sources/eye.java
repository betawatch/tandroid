// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class eye {
    public static volatile eye a;
    public static volatile eye b;
    public static final eye c;

    static {
        eye eyeVar = new eye();
        Map map = Collections.EMPTY_MAP;
        c = eyeVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (eye.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
