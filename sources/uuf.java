// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class uuf extends qnf {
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
                c = unsafe.objectFieldOffset(xuf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(xuf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(xuf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(vuf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(vuf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                cub.c(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            gic.h("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override // qnf
    public final ruf a(xuf xufVar) {
        ruf rufVar;
        ruf rufVar2 = ruf.d;
        do {
            rufVar = xufVar.b;
            if (rufVar2 == rufVar) {
                break;
            }
        } while (!e(xufVar, rufVar, rufVar2));
        return rufVar;
    }

    @Override // qnf
    public final vuf b(xuf xufVar) {
        vuf vufVar;
        vuf vufVar2 = vuf.c;
        do {
            vufVar = xufVar.c;
            if (vufVar2 == vufVar) {
                break;
            }
        } while (!g(xufVar, vufVar, vufVar2));
        return vufVar;
    }

    @Override // qnf
    public final void c(vuf vufVar, vuf vufVar2) {
        a.putObject(vufVar, f, vufVar2);
    }

    @Override // qnf
    public final void d(vuf vufVar, Thread thread) {
        a.putObject(vufVar, e, thread);
    }

    @Override // qnf
    public final boolean e(xuf xufVar, ruf rufVar, ruf rufVar2) {
        return vnf.a(a, xufVar, b, rufVar, rufVar2);
    }

    @Override // qnf
    public final boolean f(xuf xufVar, Object obj, Object obj2) {
        return vnf.a(a, xufVar, d, obj, obj2);
    }

    @Override // qnf
    public final boolean g(xuf xufVar, vuf vufVar, vuf vufVar2) {
        return vnf.a(a, xufVar, c, vufVar, vufVar2);
    }
}
