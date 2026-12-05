// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class oof extends lhf {
    public static final Unsafe a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 6));
            }
            try {
                c = unsafe.objectFieldOffset(rof.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(rof.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(rof.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(pof.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(pof.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                xob.d(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            ucc.g("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override // lhf
    public final lof a(rof rofVar) {
        lof lofVar;
        lof lofVar2 = lof.d;
        do {
            lofVar = rofVar.b;
            if (lofVar2 == lofVar) {
                break;
            }
        } while (!e(rofVar, lofVar, lofVar2));
        return lofVar;
    }

    @Override // lhf
    public final pof b(rof rofVar) {
        pof pofVar;
        pof pofVar2 = pof.c;
        do {
            pofVar = rofVar.c;
            if (pofVar2 == pofVar) {
                break;
            }
        } while (!g(rofVar, pofVar, pofVar2));
        return pofVar;
    }

    @Override // lhf
    public final void c(pof pofVar, pof pofVar2) {
        a.putObject(pofVar, f, pofVar2);
    }

    @Override // lhf
    public final void d(pof pofVar, Thread thread) {
        a.putObject(pofVar, e, thread);
    }

    @Override // lhf
    public final boolean e(rof rofVar, lof lofVar, lof lofVar2) {
        return qhf.a(a, rofVar, b, lofVar, lofVar2);
    }

    @Override // lhf
    public final boolean f(rof rofVar, Object obj, Object obj2) {
        return qhf.a(a, rofVar, d, obj, obj2);
    }

    @Override // lhf
    public final boolean g(rof rofVar, pof pofVar, pof pofVar2) {
        return qhf.a(a, rofVar, c, pofVar, pofVar2);
    }
}
