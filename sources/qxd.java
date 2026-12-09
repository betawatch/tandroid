// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qxd extends dff {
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
                c = unsafe.objectFieldOffset(xxd.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(xxd.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(xxd.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(rxd.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(rxd.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                bqb.f(e2);
            }
        } catch (PrivilegedActionException e3) {
            ffc.g("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // dff
    public final jxd a(p2e p2eVar) {
        jxd jxdVar;
        jxd jxdVar2 = jxd.d;
        do {
            jxdVar = p2eVar.b;
            if (jxdVar2 == jxdVar) {
                break;
            }
        } while (!e(p2eVar, jxdVar, jxdVar2));
        return jxdVar;
    }

    @Override // dff
    public final rxd b(p2e p2eVar) {
        rxd rxdVar;
        rxd rxdVar2 = rxd.c;
        do {
            rxdVar = p2eVar.c;
            if (rxdVar2 == rxdVar) {
                break;
            }
        } while (!g(p2eVar, rxdVar, rxdVar2));
        return rxdVar;
    }

    @Override // dff
    public final void c(rxd rxdVar, rxd rxdVar2) {
        a.putObject(rxdVar, f, rxdVar2);
    }

    @Override // dff
    public final void d(rxd rxdVar, Thread thread) {
        a.putObject(rxdVar, e, thread);
    }

    @Override // dff
    public final boolean e(p2e p2eVar, jxd jxdVar, jxd jxdVar2) {
        return fff.a(a, p2eVar, b, jxdVar, jxdVar2);
    }

    @Override // dff
    public final boolean f(xxd xxdVar, Object obj, Object obj2) {
        return fff.a(a, xxdVar, d, obj, obj2);
    }

    @Override // dff
    public final boolean g(xxd xxdVar, rxd rxdVar, rxd rxdVar2) {
        return fff.a(a, xxdVar, c, rxdVar, rxdVar2);
    }
}
