// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class dl6 {
    public static dl6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            ll llVar = new ll((byte) 0);
            llVar.b = simpleName;
            return llVar;
        }
        String simpleName2 = cls.getSimpleName();
        ll llVar2 = new ll((byte) 1);
        llVar2.b = Logger.getLogger(simpleName2);
        return llVar2;
    }

    public abstract void b(String str);
}
