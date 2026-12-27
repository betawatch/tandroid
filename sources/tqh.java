// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class tqh {
    public static rah a;

    public static synchronized lqh a(yph yphVar) {
        lqh lqhVar;
        synchronized (tqh.class) {
            rah rahVar = a;
            if (rahVar == null) {
                rahVar = new rah((byte) 4);
                a = rahVar;
            }
            lqhVar = (lqh) rahVar.c(yphVar);
        }
        return lqhVar;
    }

    public static synchronized lqh b() {
        lqh a2;
        synchronized (tqh.class) {
            a2 = a(new yph());
        }
        return a2;
    }
}
