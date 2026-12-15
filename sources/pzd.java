// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pzd extends chf {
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
                c = unsafe.objectFieldOffset(wzd.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(wzd.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(wzd.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(qzd.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(qzd.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                vrb.c(e2);
            }
        } catch (PrivilegedActionException e3) {
            rfc.h("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // chf
    public final izd a(o4e o4eVar) {
        izd izdVar;
        izd izdVar2 = izd.d;
        do {
            izdVar = o4eVar.b;
            if (izdVar2 == izdVar) {
                break;
            }
        } while (!e(o4eVar, izdVar, izdVar2));
        return izdVar;
    }

    @Override // chf
    public final qzd b(o4e o4eVar) {
        qzd qzdVar;
        qzd qzdVar2 = qzd.c;
        do {
            qzdVar = o4eVar.c;
            if (qzdVar2 == qzdVar) {
                break;
            }
        } while (!g(o4eVar, qzdVar, qzdVar2));
        return qzdVar;
    }

    @Override // chf
    public final void c(qzd qzdVar, qzd qzdVar2) {
        a.putObject(qzdVar, f, qzdVar2);
    }

    @Override // chf
    public final void d(qzd qzdVar, Thread thread) {
        a.putObject(qzdVar, e, thread);
    }

    @Override // chf
    public final boolean e(o4e o4eVar, izd izdVar, izd izdVar2) {
        return fhf.a(a, o4eVar, b, izdVar, izdVar2);
    }

    @Override // chf
    public final boolean f(wzd wzdVar, Object obj, Object obj2) {
        return fhf.a(a, wzdVar, d, obj, obj2);
    }

    @Override // chf
    public final boolean g(wzd wzdVar, qzd qzdVar, qzd qzdVar2) {
        return fhf.a(a, wzdVar, c, qzdVar, qzdVar2);
    }
}
