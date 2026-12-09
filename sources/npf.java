// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class npf extends nif {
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
                c = unsafe.objectFieldOffset(qpf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(qpf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(qpf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(opf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(opf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                bqb.f(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            ffc.g("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override // nif
    public final kpf a(qpf qpfVar) {
        kpf kpfVar;
        kpf kpfVar2 = kpf.d;
        do {
            kpfVar = qpfVar.b;
            if (kpfVar2 == kpfVar) {
                break;
            }
        } while (!e(qpfVar, kpfVar, kpfVar2));
        return kpfVar;
    }

    @Override // nif
    public final opf b(qpf qpfVar) {
        opf opfVar;
        opf opfVar2 = opf.c;
        do {
            opfVar = qpfVar.c;
            if (opfVar2 == opfVar) {
                break;
            }
        } while (!g(qpfVar, opfVar, opfVar2));
        return opfVar;
    }

    @Override // nif
    public final void c(opf opfVar, opf opfVar2) {
        a.putObject(opfVar, f, opfVar2);
    }

    @Override // nif
    public final void d(opf opfVar, Thread thread) {
        a.putObject(opfVar, e, thread);
    }

    @Override // nif
    public final boolean e(qpf qpfVar, kpf kpfVar, kpf kpfVar2) {
        return hjf.b(a, qpfVar, b, kpfVar, kpfVar2);
    }

    @Override // nif
    public final boolean f(qpf qpfVar, Object obj, Object obj2) {
        return hjf.b(a, qpfVar, d, obj, obj2);
    }

    @Override // nif
    public final boolean g(qpf qpfVar, opf opfVar, opf opfVar2) {
        return hjf.b(a, qpfVar, c, opfVar, opfVar2);
    }
}
