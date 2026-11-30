// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fse {
    public static volatile fse a;
    public static volatile fse b;
    public static final fse c;

    static {
        fse fseVar = new fse();
        Map map = Collections.EMPTY_MAP;
        c = fseVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (fse.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
