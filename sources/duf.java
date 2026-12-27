// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class duf extends cch {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 2));
            }
            try {
                c = unsafe.objectFieldOffset(kuf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(kuf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(kuf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(euf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(euf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                mvd.j(e2);
            }
        } catch (PrivilegedActionException e3) {
            mvd.h("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // cch
    public final wtf a(azf azfVar) {
        wtf wtfVar;
        wtf wtfVar2 = wtf.d;
        do {
            wtfVar = azfVar.b;
            if (wtfVar2 == wtfVar) {
                break;
            }
        } while (!e(azfVar, wtfVar, wtfVar2));
        return wtfVar;
    }

    @Override // cch
    public final euf b(azf azfVar) {
        euf eufVar;
        euf eufVar2 = euf.c;
        do {
            eufVar = azfVar.c;
            if (eufVar2 == eufVar) {
                break;
            }
        } while (!g(azfVar, eufVar, eufVar2));
        return eufVar;
    }

    @Override // cch
    public final void c(euf eufVar, euf eufVar2) {
        a.putObject(eufVar, f, eufVar2);
    }

    @Override // cch
    public final void d(euf eufVar, Thread thread) {
        a.putObject(eufVar, e, thread);
    }

    @Override // cch
    public final boolean e(azf azfVar, wtf wtfVar, wtf wtfVar2) {
        return ech.b(a, azfVar, b, wtfVar, wtfVar2);
    }

    @Override // cch
    public final boolean f(kuf kufVar, Object obj, Object obj2) {
        return ech.b(a, kufVar, d, obj, obj2);
    }

    @Override // cch
    public final boolean g(kuf kufVar, euf eufVar, euf eufVar2) {
        return ech.b(a, kufVar, c, eufVar, eufVar2);
    }
}
