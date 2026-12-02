// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class ii6 {
    public static ii6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            mk mkVar = new mk((byte) 0);
            mkVar.b = simpleName;
            return mkVar;
        }
        String simpleName2 = cls.getSimpleName();
        mk mkVar2 = new mk((byte) 1);
        mkVar2.b = Logger.getLogger(simpleName2);
        return mkVar2;
    }

    public abstract void b(String str);
}
