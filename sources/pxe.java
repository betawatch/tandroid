// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pxe {
    public static volatile pxe a;
    public static volatile pxe b;
    public static final pxe c;

    static {
        pxe pxeVar = new pxe();
        Map map = Collections.EMPTY_MAP;
        c = pxeVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (pxe.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
