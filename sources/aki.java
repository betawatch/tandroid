// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class aki {
    public static /* synthetic */ boolean a(Unsafe unsafe, hxg hxgVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(hxgVar, j, obj, obj2)) {
            if (unsafe.getObject(hxgVar, j) != obj && unsafe.getObject(hxgVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
