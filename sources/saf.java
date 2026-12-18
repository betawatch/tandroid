// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class saf {
    public static volatile saf a;
    public static volatile saf b;
    public static final saf c;

    static {
        saf safVar = new saf();
        Map map = Collections.EMPTY_MAP;
        c = safVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (saf.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
