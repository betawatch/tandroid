// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class cyf {
    public static zhf a;

    public static synchronized uxf a(ixf ixfVar) {
        uxf uxfVar;
        synchronized (cyf.class) {
            zhf zhfVar = a;
            if (zhfVar == null) {
                zhfVar = new zhf((byte) 4);
                a = zhfVar;
            }
            uxfVar = (uxf) zhfVar.c(ixfVar);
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
