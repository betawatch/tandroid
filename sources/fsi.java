// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class fsi {
    public static gci a;

    public static synchronized xri a(lri lriVar) {
        xri xriVar;
        synchronized (fsi.class) {
            gci gciVar = a;
            if (gciVar == null) {
                gciVar = new gci((byte) 4);
                a = gciVar;
            }
            xriVar = (xri) gciVar.c(lriVar);
        }
        return xriVar;
    }

    public static synchronized xri b() {
        xri a2;
        synchronized (fsi.class) {
            a2 = a(new lri());
        }
        return a2;
    }
}
