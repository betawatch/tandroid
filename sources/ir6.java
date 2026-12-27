// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ir6 {
    public static ir6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            yl ylVar = new yl((byte) 0);
            ylVar.b = simpleName;
            return ylVar;
        }
        String simpleName2 = cls.getSimpleName();
        yl ylVar2 = new yl((byte) 1);
        ylVar2.b = Logger.getLogger(simpleName2);
        return ylVar2;
    }

    public abstract void b(String str);
}
