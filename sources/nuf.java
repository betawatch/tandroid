// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class nuf {
    public static krf a;

    public static synchronized ttf a(xsf xsfVar) {
        ttf ttfVar;
        synchronized (nuf.class) {
            krf krfVar = a;
            if (krfVar == null) {
                krfVar = new krf((byte) 1);
                a = krfVar;
            }
            ttfVar = (ttf) krfVar.c(xsfVar);
        }
        return ttfVar;
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
