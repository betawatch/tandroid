// default package

import android.os.SystemClock;
import org.telegram.messenger.a;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class fx3 {
    public static double a;
    public static long b;
    public static final cy2 c = new cy2("CLOSED", (byte) 3);

    public static final Object a(kga kgaVar, long j, j15 j15Var) {
        while (true) {
            kga kgaVar2 = kgaVar;
            while (true) {
                if (kgaVar2.d >= j && !kgaVar2.d()) {
                    return kgaVar2;
                }
                Object objectVolatile = cz.a.getObjectVolatile(kgaVar2, dw2.a);
                cy2 cy2Var = c;
                if (objectVolatile == cy2Var) {
                    return cy2Var;
                }
                kgaVar = (kga) ((dw2) objectVolatile);
                if (kgaVar == null) {
                    kga kgaVar3 = (kga) j15Var.invoke(Long.valueOf(kgaVar2.d + 1), kgaVar2);
                    while (true) {
                        Unsafe unsafe = cz.a;
                        long j2 = dw2.a;
                        if (unsafe.compareAndSwapObject(kgaVar2, j2, (Object) null, kgaVar3)) {
                            if (kgaVar2.d()) {
                                kgaVar2.e();
                            }
                            kgaVar2 = kgaVar3;
                        } else if (unsafe.getObjectVolatile(kgaVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static synchronized long b() {
        synchronized (fx3.class) {
            if (b == 0 || SystemClock.elapsedRealtime() - b > 60000) {
                return pf3.d(a.b).b();
            }
            return (long) a;
        }
    }
}
