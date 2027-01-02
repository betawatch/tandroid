// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class mni {
    public static /* synthetic */ boolean a(Unsafe unsafe, toi toiVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(toiVar, j, obj, obj2)) {
            if (unsafe.getObject(toiVar, j) != obj && unsafe.getObject(toiVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
