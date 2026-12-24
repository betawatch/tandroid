// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class dlf {
    public static aif a;

    public static synchronized ikf a(njf njfVar) {
        ikf ikfVar;
        synchronized (dlf.class) {
            aif aifVar = a;
            if (aifVar == null) {
                aifVar = new aif((byte) 1);
                a = aifVar;
            }
            ikfVar = (ikf) aifVar.c(njfVar);
        }
        return ikfVar;
    }

    public abstract void b(Exception exc);
}
