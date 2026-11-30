// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class n9f {
    public static l6f a;

    public static int a(int i, int i2) {
        if (i2 < 0) {
            l07.e("cannot store more than MAX_VALUE elements");
            return 0;
        }
        int i3 = i + (i >> 1) + 1;
        if (i3 < i2) {
            i3 = Integer.highestOneBit(i2 - 1) << 1;
        }
        return i3 < 0 ? ConnectionsManager.DEFAULT_DATACENTER_ID : i3;
    }

    public static synchronized t8f b(y7f y7fVar) {
        t8f t8fVar;
        synchronized (n9f.class) {
            l6f l6fVar = a;
            if (l6fVar == null) {
                l6fVar = new l6f((byte) 1);
                a = l6fVar;
            }
            t8fVar = (t8f) l6fVar.c(y7fVar);
        }
        return t8fVar;
    }
}
