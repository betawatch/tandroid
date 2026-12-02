// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
