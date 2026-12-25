// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class or6 {
    public static or6 a(Class cls) {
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
