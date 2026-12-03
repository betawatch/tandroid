// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class idf {
    public static gaf b;
    public final /* synthetic */ byte a = 1;

    public static synchronized ocf a(tbf tbfVar) {
        ocf ocfVar;
        synchronized (idf.class) {
            gaf gafVar = b;
            if (gafVar == null) {
                gafVar = new gaf((byte) 1);
                b = gafVar;
            }
            ocfVar = (ocf) gafVar.c(tbfVar);
        }
        return ocfVar;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return ((xnf) this).c.toString();
            default:
                return super.toString();
        }
    }
}
