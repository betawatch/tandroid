// default package

import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class tdh {
    public static rah a;

    public static int a(luf lufVar) {
        Iterator it = lufVar.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i += next != null ? next.hashCode() : 0;
        }
        return i;
    }

    public static synchronized zch b(dch dchVar) {
        zch zchVar;
        synchronized (tdh.class) {
            rah rahVar = a;
            if (rahVar == null) {
                rahVar = new rah((byte) 1);
                a = rahVar;
            }
            zchVar = (zch) rahVar.c(dchVar);
        }
        return zchVar;
    }
}
