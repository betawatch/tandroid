// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class suf {
    public static pef a;

    public static synchronized kuf a(ytf ytfVar) {
        kuf kufVar;
        synchronized (suf.class) {
            pef pefVar = a;
            if (pefVar == null) {
                pefVar = new pef((byte) 4);
                a = pefVar;
            }
            kufVar = (kuf) pefVar.c(ytfVar);
        }
        return kufVar;
    }

    public static synchronized kuf b() {
        kuf a2;
        synchronized (suf.class) {
            a2 = a(new ytf());
        }
        return a2;
    }
}
