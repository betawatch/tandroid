// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class al6 {
    public static al6 a(Class cls) {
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
