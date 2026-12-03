// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class ji6 {
    public static ji6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            nk nkVar = new nk((byte) 0);
            nkVar.b = simpleName;
            return nkVar;
        }
        String simpleName2 = cls.getSimpleName();
        nk nkVar2 = new nk((byte) 1);
        nkVar2.b = Logger.getLogger(simpleName2);
        return nkVar2;
    }

    public abstract void b(String str);
}
