// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class iq6 {
    public static iq6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            al alVar = new al((byte) 0);
            alVar.b = simpleName;
            return alVar;
        }
        String simpleName2 = cls.getSimpleName();
        al alVar2 = new al((byte) 1);
        alVar2.b = Logger.getLogger(simpleName2);
        return alVar2;
    }

    public abstract void b(String str);
}
