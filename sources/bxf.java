// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class bxf {
    public static aif a;

    public static synchronized jwf a(mvf mvfVar) {
        jwf jwfVar;
        synchronized (bxf.class) {
            aif aifVar = a;
            if (aifVar == null) {
                aifVar = new aif((byte) 3);
                a = aifVar;
            }
            jwfVar = (jwf) aifVar.c(mvfVar);
        }
        return jwfVar;
    }
}
