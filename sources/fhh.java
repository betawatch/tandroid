// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class fhh {
    public static rah a;

    public static synchronized tfh a(afh afhVar) {
        tfh tfhVar;
        synchronized (fhh.class) {
            rah rahVar = a;
            if (rahVar == null) {
                rahVar = new rah((byte) 2);
                a = rahVar;
            }
            tfhVar = (tfh) rahVar.c(afhVar);
        }
        return tfhVar;
    }

    public static synchronized tfh b() {
        tfh a2;
        synchronized (fhh.class) {
            a2 = a(new afh());
        }
        return a2;
    }

    public static int c(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }
}
