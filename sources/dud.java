// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dud extends kbf {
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
                c = unsafe.objectFieldOffset(kud.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(kud.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(kud.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(eud.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(eud.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                qmb.h(e2);
            }
        } catch (PrivilegedActionException e3) {
            kic.g("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // kbf
    public final wtd a(bzd bzdVar) {
        wtd wtdVar;
        wtd wtdVar2 = wtd.d;
        do {
            wtdVar = bzdVar.b;
            if (wtdVar2 == wtdVar) {
                break;
            }
        } while (!e(bzdVar, wtdVar, wtdVar2));
        return wtdVar;
    }

    @Override // kbf
    public final eud b(bzd bzdVar) {
        eud eudVar;
        eud eudVar2 = eud.c;
        do {
            eudVar = bzdVar.c;
            if (eudVar2 == eudVar) {
                break;
            }
        } while (!g(bzdVar, eudVar, eudVar2));
        return eudVar;
    }

    @Override // kbf
    public final void c(eud eudVar, eud eudVar2) {
        a.putObject(eudVar, f, eudVar2);
    }

    @Override // kbf
    public final void d(eud eudVar, Thread thread) {
        a.putObject(eudVar, e, thread);
    }

    @Override // kbf
    public final boolean e(bzd bzdVar, wtd wtdVar, wtd wtdVar2) {
        return obf.a(a, bzdVar, b, wtdVar, wtdVar2);
    }

    @Override // kbf
    public final boolean f(kud kudVar, Object obj, Object obj2) {
        return obf.a(a, kudVar, d, obj, obj2);
    }

    @Override // kbf
    public final boolean g(kud kudVar, eud eudVar, eud eudVar2) {
        return obf.a(a, kudVar, c, eudVar, eudVar2);
    }
}
