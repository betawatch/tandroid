// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class gof {
    public static f9f a;

    public static synchronized onf a(rmf rmfVar) {
        onf onfVar;
        synchronized (gof.class) {
            f9f f9fVar = a;
            if (f9fVar == null) {
                f9fVar = new f9f((byte) 3);
                a = f9fVar;
            }
            onfVar = (onf) f9fVar.c(rmfVar);
        }
        return onfVar;
    }
}
