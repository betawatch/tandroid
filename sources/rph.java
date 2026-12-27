// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class rph {
    public static rah a;

    public static synchronized zoh a(coh cohVar) {
        zoh zohVar;
        synchronized (rph.class) {
            rah rahVar = a;
            if (rahVar == null) {
                rahVar = new rah((byte) 3);
                a = rahVar;
            }
            zohVar = (zoh) rahVar.c(cohVar);
        }
        return zohVar;
    }
}
