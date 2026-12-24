// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class rr6 {
    public static rr6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            am amVar = new am((byte) 0);
            amVar.b = simpleName;
            return amVar;
        }
        String simpleName2 = cls.getSimpleName();
        am amVar2 = new am((byte) 1);
        amVar2.b = Logger.getLogger(simpleName2);
        return amVar2;
    }

    public abstract void b(String str);
}
