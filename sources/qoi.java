// default package

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qoi extends jni {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new zgf((byte) 5));
            }
            try {
                c = unsafe.objectFieldOffset(toi.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(toi.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(toi.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(roi.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(roi.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                o7f.i(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            o7f.g("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override // jni
    public final noi a(toi toiVar) {
        noi noiVar;
        noi noiVar2 = noi.d;
        do {
            noiVar = toiVar.b;
            if (noiVar2 == noiVar) {
                break;
            }
        } while (!e(toiVar, noiVar, noiVar2));
        return noiVar;
    }

    @Override // jni
    public final roi b(toi toiVar) {
        roi roiVar;
        roi roiVar2 = roi.c;
        do {
            roiVar = toiVar.c;
            if (roiVar2 == roiVar) {
                break;
            }
        } while (!g(toiVar, roiVar, roiVar2));
        return roiVar;
    }

    @Override // jni
    public final void c(roi roiVar, roi roiVar2) {
        a.putObject(roiVar, f, roiVar2);
    }

    @Override // jni
    public final void d(roi roiVar, Thread thread) {
        a.putObject(roiVar, e, thread);
    }

    @Override // jni
    public final boolean e(toi toiVar, noi noiVar, noi noiVar2) {
        return mni.a(a, toiVar, b, noiVar, noiVar2);
    }

    @Override // jni
    public final boolean f(toi toiVar, Object obj, Object obj2) {
        return mni.a(a, toiVar, d, obj, obj2);
    }

    @Override // jni
    public final boolean g(toi toiVar, roi roiVar, roi roiVar2) {
        return mni.a(a, toiVar, c, roiVar, roiVar2);
    }
}
