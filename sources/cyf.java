// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class cyf {
    public static aif a;

    public static synchronized uxf a(ixf ixfVar) {
        uxf uxfVar;
        synchronized (cyf.class) {
            aif aifVar = a;
            if (aifVar == null) {
                aifVar = new aif((byte) 4);
                a = aifVar;
            }
            uxfVar = (uxf) aifVar.c(ixfVar);
        }
        return uxfVar;
    }

    public static synchronized uxf b() {
        uxf a2;
        synchronized (cyf.class) {
            a2 = a(new ixf());
        }
        return a2;
    }
}
