// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class bl6 {
    public static bl6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            zk zkVar = new zk((byte) 0);
            zkVar.b = simpleName;
            return zkVar;
        }
        String simpleName2 = cls.getSimpleName();
        zk zkVar2 = new zk((byte) 1);
        zkVar2.b = Logger.getLogger(simpleName2);
        return zkVar2;
    }

    public abstract void b(String str);
}
