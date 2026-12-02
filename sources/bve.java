// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class bve {
    public static volatile bve a;
    public static volatile bve b;
    public static final bve c;

    static {
        bve bveVar = new bve();
        Map map = Collections.EMPTY_MAP;
        c = bveVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (bve.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
