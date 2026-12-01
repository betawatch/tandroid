// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ave {
    public static volatile ave a;
    public static volatile ave b;
    public static final ave c;

    static {
        ave aveVar = new ave();
        Map map = Collections.EMPTY_MAP;
        c = aveVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (ave.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
