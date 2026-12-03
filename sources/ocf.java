// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class ocf {
    public static /* synthetic */ boolean a(Unsafe unsafe, jvd jvdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(jvdVar, j, obj, obj2)) {
            if (unsafe.getObject(jvdVar, j) != obj && unsafe.getObject(jvdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
