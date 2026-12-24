// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class bxf {
    public static zhf a;

    public static synchronized jwf a(mvf mvfVar) {
        jwf jwfVar;
        synchronized (bxf.class) {
            zhf zhfVar = a;
            if (zhfVar == null) {
                zhfVar = new zhf((byte) 3);
                a = zhfVar;
            }
            jwfVar = (jwf) zhfVar.c(mvfVar);
        }
        return jwfVar;
    }
}
