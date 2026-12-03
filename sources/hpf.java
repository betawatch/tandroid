// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
