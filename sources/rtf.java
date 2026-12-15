// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class rtf {
    public static pef a;

    public static synchronized zsf a(csf csfVar) {
        zsf zsfVar;
        synchronized (rtf.class) {
            pef pefVar = a;
            if (pefVar == null) {
                pefVar = new pef((byte) 3);
                a = pefVar;
            }
            zsfVar = (zsf) pefVar.c(csfVar);
        }
        return zsfVar;
    }
}
