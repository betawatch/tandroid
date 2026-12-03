// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class hdf {
    public static faf b;
    public final /* synthetic */ byte a = 1;

    public static synchronized ncf a(sbf sbfVar) {
        ncf ncfVar;
        synchronized (hdf.class) {
            faf fafVar = b;
            if (fafVar == null) {
                fafVar = new faf((byte) 1);
                b = fafVar;
            }
            ncfVar = (ncf) fafVar.c(sbfVar);
        }
        return ncfVar;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return ((wnf) this).c.toString();
            default:
                return super.toString();
        }
    }
}
