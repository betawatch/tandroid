// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class pcf {
    public static /* synthetic */ boolean a(Unsafe unsafe, kvd kvdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(kvdVar, j, obj, obj2)) {
            if (unsafe.getObject(kvdVar, j) != obj && unsafe.getObject(kvdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
