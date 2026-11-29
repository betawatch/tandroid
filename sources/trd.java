// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class trd extends y8f {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 2));
            }
            try {
                c = unsafe.objectFieldOffset(asd.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(asd.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(asd.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(urd.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(urd.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                okb.i(e2);
            }
        } catch (PrivilegedActionException e3) {
            okb.h("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // y8f
    public final mrd a(twd twdVar) {
        mrd mrdVar;
        mrd mrdVar2 = mrd.d;
        do {
            mrdVar = twdVar.b;
            if (mrdVar2 == mrdVar) {
                break;
            }
        } while (!e(twdVar, mrdVar, mrdVar2));
        return mrdVar;
    }

    @Override // y8f
    public final urd b(twd twdVar) {
        urd urdVar;
        urd urdVar2 = urd.c;
        do {
            urdVar = twdVar.c;
            if (urdVar2 == urdVar) {
                break;
            }
        } while (!g(twdVar, urdVar, urdVar2));
        return urdVar;
    }

    @Override // y8f
    public final void c(urd urdVar, urd urdVar2) {
        a.putObject(urdVar, f, urdVar2);
    }

    @Override // y8f
    public final void d(urd urdVar, Thread thread) {
        a.putObject(urdVar, e, thread);
    }

    @Override // y8f
    public final boolean e(twd twdVar, mrd mrdVar, mrd mrdVar2) {
        return c9f.a(a, twdVar, b, mrdVar, mrdVar2);
    }

    @Override // y8f
    public final boolean f(asd asdVar, Object obj, Object obj2) {
        return c9f.a(a, asdVar, d, obj, obj2);
    }

    @Override // y8f
    public final boolean g(asd asdVar, urd urdVar, urd urdVar2) {
        return c9f.a(a, asdVar, c, urdVar, urdVar2);
    }
}
