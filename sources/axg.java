// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class axg extends xji {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new zgf((byte) 1));
            }
            try {
                c = unsafe.objectFieldOffset(hxg.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(hxg.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(hxg.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(bxg.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(bxg.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                o7f.i(e2);
            }
        } catch (PrivilegedActionException e3) {
            o7f.g("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // xji
    public final twg a(y1h y1hVar) {
        twg twgVar;
        twg twgVar2 = twg.d;
        do {
            twgVar = y1hVar.b;
            if (twgVar2 == twgVar) {
                break;
            }
        } while (!e(y1hVar, twgVar, twgVar2));
        return twgVar;
    }

    @Override // xji
    public final bxg b(y1h y1hVar) {
        bxg bxgVar;
        bxg bxgVar2 = bxg.c;
        do {
            bxgVar = y1hVar.c;
            if (bxgVar2 == bxgVar) {
                break;
            }
        } while (!g(y1hVar, bxgVar, bxgVar2));
        return bxgVar;
    }

    @Override // xji
    public final void c(bxg bxgVar, bxg bxgVar2) {
        a.putObject(bxgVar, f, bxgVar2);
    }

    @Override // xji
    public final void d(bxg bxgVar, Thread thread) {
        a.putObject(bxgVar, e, thread);
    }

    @Override // xji
    public final boolean e(y1h y1hVar, twg twgVar, twg twgVar2) {
        return aki.a(a, y1hVar, b, twgVar, twgVar2);
    }

    @Override // xji
    public final boolean f(hxg hxgVar, Object obj, Object obj2) {
        return aki.a(a, hxgVar, d, obj, obj2);
    }

    @Override // xji
    public final boolean g(hxg hxgVar, bxg bxgVar, bxg bxgVar2) {
        return aki.a(a, hxgVar, c, bxgVar, bxgVar2);
    }
}
