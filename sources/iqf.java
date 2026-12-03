// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
