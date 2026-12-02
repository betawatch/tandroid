// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class hpf {
    public static gaf a;

    public static synchronized pof a(snf snfVar) {
        pof pofVar;
        synchronized (hpf.class) {
            gaf gafVar = a;
            if (gafVar == null) {
                gafVar = new gaf((byte) 3);
                a = gafVar;
            }
            pofVar = (pof) gafVar.c(snfVar);
        }
        return pofVar;
    }
}
