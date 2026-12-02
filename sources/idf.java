// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
