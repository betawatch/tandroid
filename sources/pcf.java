// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
