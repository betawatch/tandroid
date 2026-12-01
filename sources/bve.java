// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
