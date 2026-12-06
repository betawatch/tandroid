// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class csf {
    public static acf a;

    public static synchronized urf a(irf irfVar) {
        urf urfVar;
        synchronized (csf.class) {
            acf acfVar = a;
            if (acfVar == null) {
                acfVar = new acf((byte) 4);
                a = acfVar;
            }
            urfVar = (urf) acfVar.c(irfVar);
        }
        return urfVar;
    }

    public static synchronized urf b() {
        urf a2;
        synchronized (csf.class) {
            a2 = a(new irf());
        }
        return a2;
    }
}
