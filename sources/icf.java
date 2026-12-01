// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
