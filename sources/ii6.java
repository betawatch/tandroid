// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
