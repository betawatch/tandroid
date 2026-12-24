// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class fr6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = ez.a;
        a = unsafe.objectFieldOffset(fr6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(fr6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(fr6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(fr6 fr6Var, int i) {
        fr6 fr6Var2;
        fr6 fr6Var3;
        while (true) {
            fr6 h = this.h();
            if (h instanceof mk6) {
                return (((mk6) h).d & i) == 0 && h.c(fr6Var, i);
            }
            Unsafe unsafe = ez.a;
            unsafe.putObjectVolatile(fr6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(fr6Var, j, this);
            while (true) {
                Unsafe unsafe2 = ez.a;
                fr6Var2 = this;
                fr6Var3 = fr6Var;
                if (unsafe2.compareAndSwapObject(h, a, fr6Var2, fr6Var3)) {
                    fr6Var3.e(fr6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != fr6Var2) {
                    break;
                }
                this = fr6Var2;
                fr6Var = fr6Var3;
            }
            this = fr6Var2;
            fr6Var = fr6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fr6 d() {
        fr6 fr6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = ez.a;
            long j = b;
            fr6 fr6Var2 = (fr6) unsafe2.getObjectVolatile(this, j);
            fr6 fr6Var3 = null;
            fr6 fr6Var4 = fr6Var2;
            while (fr6Var4 != null) {
                Unsafe unsafe3 = ez.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(fr6Var4, j2);
                if (objectVolatile != this) {
                    fr6 fr6Var5 = fr6Var2;
                    fr6Var = this;
                    if (fr6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof vr9)) {
                        objectVolatile.getClass();
                        fr6Var3 = fr6Var4;
                        fr6Var4 = (fr6) objectVolatile;
                    } else if (fr6Var3 != null) {
                        fr6 fr6Var6 = ((vr9) objectVolatile).a;
                        do {
                            fr6 fr6Var7 = fr6Var4;
                            unsafe = ez.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(fr6Var3, a, fr6Var7, fr6Var6);
                            fr6Var4 = fr6Var7;
                            if (compareAndSwapObject) {
                                this = fr6Var;
                                fr6Var4 = fr6Var3;
                                fr6Var2 = fr6Var5;
                                fr6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(fr6Var3, j2) == fr6Var4);
                    } else {
                        if (fr6Var4 == null) {
                            w5c.o();
                            return null;
                        }
                        fr6Var4 = (fr6) unsafe3.getObjectVolatile(fr6Var4, j);
                    }
                    this = fr6Var;
                    fr6Var2 = fr6Var5;
                } else {
                    if (fr6Var2 == fr6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = ez.a;
                        fr6 fr6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(fr6Var8, b, fr6Var2, fr6Var4);
                        fr6 fr6Var9 = fr6Var2;
                        fr6Var = fr6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(fr6Var, j) == fr6Var9) {
                            this = fr6Var;
                            fr6Var2 = fr6Var9;
                        }
                    }
                }
                this = fr6Var;
            }
            w5c.o();
            return null;
        }
    }

    public final void e(fr6 fr6Var) {
        fr6 fr6Var2;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = b;
            fr6 fr6Var3 = (fr6) unsafe.getObjectVolatile(fr6Var, j);
            if (this.f() != fr6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ez.a;
                fr6Var2 = this;
                fr6 fr6Var4 = fr6Var;
                if (unsafe2.compareAndSwapObject(fr6Var4, b, fr6Var3, fr6Var2)) {
                    if (fr6Var2.i()) {
                        fr6Var4.d();
                        return;
                    }
                    return;
                } else {
                    fr6Var = fr6Var4;
                    if (unsafe2.getObjectVolatile(fr6Var4, j) != fr6Var3) {
                        break;
                    } else {
                        this = fr6Var2;
                    }
                }
            }
            this = fr6Var2;
        }
    }

    public final Object f() {
        return ez.a.getObjectVolatile(this, a);
    }

    public final fr6 g() {
        Object f = f();
        vr9 vr9Var = f instanceof vr9 ? (vr9) f : null;
        if (vr9Var != null) {
            return vr9Var.a;
        }
        f.getClass();
        return (fr6) f;
    }

    public final fr6 h() {
        fr6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = ez.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            fr6 fr6Var = (fr6) objectVolatile;
            if (!fr6Var.i()) {
                return fr6Var;
            }
            objectVolatile = ez.a.getObjectVolatile(fr6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof vr9;
    }

    public String toString() {
        return new er6(this, qe3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + qe3.a(this);
    }
}
