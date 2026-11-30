// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hrd extends m8f {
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
                c = unsafe.objectFieldOffset(ord.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(ord.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(ord.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(ird.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(ird.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                wtb.m(e2);
            }
        } catch (PrivilegedActionException e3) {
            wtb.j("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // m8f
    public final ard a(gwd gwdVar) {
        ard ardVar;
        ard ardVar2 = ard.d;
        do {
            ardVar = gwdVar.b;
            if (ardVar2 == ardVar) {
                break;
            }
        } while (!e(gwdVar, ardVar, ardVar2));
        return ardVar;
    }

    @Override // m8f
    public final ird b(gwd gwdVar) {
        ird irdVar;
        ird irdVar2 = ird.c;
        do {
            irdVar = gwdVar.c;
            if (irdVar2 == irdVar) {
                break;
            }
        } while (!g(gwdVar, irdVar, irdVar2));
        return irdVar;
    }

    @Override // m8f
    public final void c(ird irdVar, ird irdVar2) {
        a.putObject(irdVar, f, irdVar2);
    }

    @Override // m8f
    public final void d(ird irdVar, Thread thread) {
        a.putObject(irdVar, e, thread);
    }

    @Override // m8f
    public final boolean e(gwd gwdVar, ard ardVar, ard ardVar2) {
        return q8f.a(a, gwdVar, b, ardVar, ardVar2);
    }

    @Override // m8f
    public final boolean f(ord ordVar, Object obj, Object obj2) {
        return q8f.a(a, ordVar, d, obj, obj2);
    }

    @Override // m8f
    public final boolean g(ord ordVar, ird irdVar, ird irdVar2) {
        return q8f.a(a, ordVar, c, irdVar, irdVar2);
    }
}
