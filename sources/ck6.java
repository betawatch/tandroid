// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class ck6 {
    public static ck6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            yk ykVar = new yk((byte) 0);
            ykVar.b = simpleName;
            return ykVar;
        }
        String simpleName2 = cls.getSimpleName();
        yk ykVar2 = new yk((byte) 1);
        ykVar2.b = Logger.getLogger(simpleName2);
        return ykVar2;
    }

    public abstract void b(String str);
}
