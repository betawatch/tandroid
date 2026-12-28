// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ahi {
    public static z0i a;

    public static synchronized sgi a(ggi ggiVar) {
        sgi sgiVar;
        synchronized (ahi.class) {
            z0i z0iVar = a;
            if (z0iVar == null) {
                z0iVar = new z0i((byte) 4);
                a = z0iVar;
            }
            sgiVar = (sgi) z0iVar.c(ggiVar);
        }
        return sgiVar;
    }

    public static synchronized sgi b() {
        sgi a2;
        synchronized (ahi.class) {
            a2 = a(new ggi());
        }
        return a2;
    }
}
