// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class eri {
    public static gci a;

    public static synchronized mqi a(ppi ppiVar) {
        mqi mqiVar;
        synchronized (eri.class) {
            gci gciVar = a;
            if (gciVar == null) {
                gciVar = new gci((byte) 3);
                a = gciVar;
            }
            mqiVar = (mqi) gciVar.c(ppiVar);
        }
        return mqiVar;
    }
}
