// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nye {
    public static volatile nye a;
    public static volatile nye b;
    public static final nye c;

    static {
        nye nyeVar = new nye();
        Map map = Collections.EMPTY_MAP;
        c = nyeVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (nye.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
