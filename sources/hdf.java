// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
