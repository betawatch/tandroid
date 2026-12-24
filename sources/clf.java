// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class clf {
    public static zhf a;

    public static synchronized hkf a(mjf mjfVar) {
        hkf hkfVar;
        synchronized (clf.class) {
            zhf zhfVar = a;
            if (zhfVar == null) {
                zhfVar = new zhf((byte) 1);
                a = zhfVar;
            }
            hkfVar = (hkf) zhfVar.c(mjfVar);
        }
        return hkfVar;
    }

    public abstract void b(Exception exc);
}
