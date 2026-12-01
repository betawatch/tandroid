// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class hcf {
    public static f9f b;
    public final /* synthetic */ byte a = 1;

    public static synchronized nbf a(saf safVar) {
        nbf nbfVar;
        synchronized (hcf.class) {
            f9f f9fVar = b;
            if (f9fVar == null) {
                f9fVar = new f9f((byte) 1);
                b = f9fVar;
            }
            nbfVar = (nbf) f9fVar.c(safVar);
        }
        return nbfVar;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return ((wmf) this).c.toString();
            default:
                return super.toString();
        }
    }
}
