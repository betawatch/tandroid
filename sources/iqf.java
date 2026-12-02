// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class iqf {
    public static gaf a;

    public static synchronized aqf a(opf opfVar) {
        aqf aqfVar;
        synchronized (iqf.class) {
            gaf gafVar = a;
            if (gafVar == null) {
                gafVar = new gaf((byte) 4);
                a = gafVar;
            }
            aqfVar = (aqf) gafVar.c(opfVar);
        }
        return aqfVar;
    }

    public static synchronized aqf b() {
        aqf a2;
        synchronized (iqf.class) {
            a2 = a(new opf());
        }
        return a2;
    }
}
