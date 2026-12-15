// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class dl6 {
    public static dl6 a(Class cls) {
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
