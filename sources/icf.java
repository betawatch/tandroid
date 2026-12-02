// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class icf {
    public static g9f b;
    public final /* synthetic */ byte a = 1;

    public static synchronized obf a(taf tafVar) {
        obf obfVar;
        synchronized (icf.class) {
            g9f g9fVar = b;
            if (g9fVar == null) {
                g9fVar = new g9f((byte) 1);
                b = g9fVar;
            }
            obfVar = (obf) g9fVar.c(tafVar);
        }
        return obfVar;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return ((xmf) this).c.toString();
            default:
                return super.toString();
        }
    }
}
