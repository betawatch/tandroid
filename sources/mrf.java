// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class mrf {
    public static lcf a;

    public static synchronized uqf a(xpf xpfVar) {
        uqf uqfVar;
        synchronized (mrf.class) {
            lcf lcfVar = a;
            if (lcfVar == null) {
                lcfVar = new lcf((byte) 3);
                a = lcfVar;
            }
            uqfVar = (uqf) lcfVar.c(xpfVar);
        }
        return uqfVar;
    }
}
