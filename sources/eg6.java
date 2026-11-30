// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class eg6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = ex.a;
        a = unsafe.objectFieldOffset(eg6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(eg6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(eg6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(eg6 eg6Var, int i) {
        eg6 eg6Var2;
        eg6 eg6Var3;
        while (true) {
            eg6 h = this.h();
            if (h instanceof m96) {
                return (((m96) h).d & i) == 0 && h.c(eg6Var, i);
            }
            Unsafe unsafe = ex.a;
            unsafe.putObjectVolatile(eg6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(eg6Var, j, this);
            while (true) {
                Unsafe unsafe2 = ex.a;
                eg6Var2 = this;
                eg6Var3 = eg6Var;
                if (unsafe2.compareAndSwapObject(h, a, eg6Var2, eg6Var3)) {
                    eg6Var3.e(eg6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != eg6Var2) {
                    break;
                }
                this = eg6Var2;
                eg6Var = eg6Var3;
            }
            this = eg6Var2;
            eg6Var = eg6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eg6 d() {
        eg6 eg6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = ex.a;
            long j = b;
            eg6 eg6Var2 = (eg6) unsafe2.getObjectVolatile(this, j);
            eg6 eg6Var3 = null;
            eg6 eg6Var4 = eg6Var2;
            while (eg6Var4 != null) {
                Unsafe unsafe3 = ex.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(eg6Var4, j2);
                if (objectVolatile != this) {
                    eg6 eg6Var5 = eg6Var2;
                    eg6Var = this;
                    if (eg6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof ud9)) {
                        objectVolatile.getClass();
                        eg6Var3 = eg6Var4;
                        eg6Var4 = (eg6) objectVolatile;
                    } else if (eg6Var3 != null) {
                        eg6 eg6Var6 = ((ud9) objectVolatile).a;
                        do {
                            eg6 eg6Var7 = eg6Var4;
                            unsafe = ex.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(eg6Var3, a, eg6Var7, eg6Var6);
                            eg6Var4 = eg6Var7;
                            if (compareAndSwapObject) {
                                this = eg6Var;
                                eg6Var4 = eg6Var3;
                                eg6Var2 = eg6Var5;
                                eg6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(eg6Var3, j2) == eg6Var4);
                    } else {
                        if (eg6Var4 == null) {
                            fhc.d();
                            return null;
                        }
                        eg6Var4 = (eg6) unsafe3.getObjectVolatile(eg6Var4, j);
                    }
                    this = eg6Var;
                    eg6Var2 = eg6Var5;
                } else {
                    if (eg6Var2 == eg6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = ex.a;
                        eg6 eg6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(eg6Var8, b, eg6Var2, eg6Var4);
                        eg6 eg6Var9 = eg6Var2;
                        eg6Var = eg6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(eg6Var, j) == eg6Var9) {
                            this = eg6Var;
                            eg6Var2 = eg6Var9;
                        }
                    }
                }
                this = eg6Var;
            }
            fhc.d();
            return null;
        }
    }

    public final void e(eg6 eg6Var) {
        eg6 eg6Var2;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = b;
            eg6 eg6Var3 = (eg6) unsafe.getObjectVolatile(eg6Var, j);
            if (this.f() != eg6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ex.a;
                eg6Var2 = this;
                eg6 eg6Var4 = eg6Var;
                if (unsafe2.compareAndSwapObject(eg6Var4, b, eg6Var3, eg6Var2)) {
                    if (eg6Var2.i()) {
                        eg6Var4.d();
                        return;
                    }
                    return;
                } else {
                    eg6Var = eg6Var4;
                    if (unsafe2.getObjectVolatile(eg6Var4, j) != eg6Var3) {
                        break;
                    } else {
                        this = eg6Var2;
                    }
                }
            }
            this = eg6Var2;
        }
    }

    public final Object f() {
        return ex.a.getObjectVolatile(this, a);
    }

    public final eg6 g() {
        Object f = f();
        ud9 ud9Var = f instanceof ud9 ? (ud9) f : null;
        if (ud9Var != null) {
            return ud9Var.a;
        }
        f.getClass();
        return (eg6) f;
    }

    public final eg6 h() {
        eg6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = ex.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            eg6 eg6Var = (eg6) objectVolatile;
            if (!eg6Var.i()) {
                return eg6Var;
            }
            objectVolatile = ex.a.getObjectVolatile(eg6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof ud9;
    }

    public String toString() {
        return new dg6(this, x93.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + x93.a(this);
    }
}
