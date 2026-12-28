// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class rk6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = ny.a;
        a = unsafe.objectFieldOffset(rk6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(rk6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(rk6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(rk6 rk6Var, int i) {
        rk6 rk6Var2;
        rk6 rk6Var3;
        while (true) {
            rk6 h = this.h();
            if (h instanceof be6) {
                return (((be6) h).d & i) == 0 && h.c(rk6Var, i);
            }
            Unsafe unsafe = ny.a;
            unsafe.putObjectVolatile(rk6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(rk6Var, j, this);
            while (true) {
                Unsafe unsafe2 = ny.a;
                rk6Var2 = this;
                rk6Var3 = rk6Var;
                if (unsafe2.compareAndSwapObject(h, a, rk6Var2, rk6Var3)) {
                    rk6Var3.e(rk6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != rk6Var2) {
                    break;
                }
                this = rk6Var2;
                rk6Var = rk6Var3;
            }
            this = rk6Var2;
            rk6Var = rk6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rk6 d() {
        rk6 rk6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = ny.a;
            long j = b;
            rk6 rk6Var2 = (rk6) unsafe2.getObjectVolatile(this, j);
            rk6 rk6Var3 = null;
            rk6 rk6Var4 = rk6Var2;
            while (rk6Var4 != null) {
                Unsafe unsafe3 = ny.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(rk6Var4, j2);
                if (objectVolatile != this) {
                    rk6 rk6Var5 = rk6Var2;
                    rk6Var = this;
                    if (rk6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof ki9)) {
                        objectVolatile.getClass();
                        rk6Var3 = rk6Var4;
                        rk6Var4 = (rk6) objectVolatile;
                    } else if (rk6Var3 != null) {
                        rk6 rk6Var6 = ((ki9) objectVolatile).a;
                        do {
                            rk6 rk6Var7 = rk6Var4;
                            unsafe = ny.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(rk6Var3, a, rk6Var7, rk6Var6);
                            rk6Var4 = rk6Var7;
                            if (compareAndSwapObject) {
                                this = rk6Var;
                                rk6Var4 = rk6Var3;
                                rk6Var2 = rk6Var5;
                                rk6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(rk6Var3, j2) == rk6Var4);
                    } else {
                        if (rk6Var4 == null) {
                            wte.g();
                            return null;
                        }
                        rk6Var4 = (rk6) unsafe3.getObjectVolatile(rk6Var4, j);
                    }
                    this = rk6Var;
                    rk6Var2 = rk6Var5;
                } else {
                    if (rk6Var2 == rk6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = ny.a;
                        rk6 rk6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(rk6Var8, b, rk6Var2, rk6Var4);
                        rk6 rk6Var9 = rk6Var2;
                        rk6Var = rk6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(rk6Var, j) == rk6Var9) {
                            this = rk6Var;
                            rk6Var2 = rk6Var9;
                        }
                    }
                }
                this = rk6Var;
            }
            wte.g();
            return null;
        }
    }

    public final void e(rk6 rk6Var) {
        rk6 rk6Var2;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = b;
            rk6 rk6Var3 = (rk6) unsafe.getObjectVolatile(rk6Var, j);
            if (this.f() != rk6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ny.a;
                rk6Var2 = this;
                rk6 rk6Var4 = rk6Var;
                if (unsafe2.compareAndSwapObject(rk6Var4, b, rk6Var3, rk6Var2)) {
                    if (rk6Var2.i()) {
                        rk6Var4.d();
                        return;
                    }
                    return;
                } else {
                    rk6Var = rk6Var4;
                    if (unsafe2.getObjectVolatile(rk6Var4, j) != rk6Var3) {
                        break;
                    } else {
                        this = rk6Var2;
                    }
                }
            }
            this = rk6Var2;
        }
    }

    public final Object f() {
        return ny.a.getObjectVolatile(this, a);
    }

    public final rk6 g() {
        Object f = f();
        ki9 ki9Var = f instanceof ki9 ? (ki9) f : null;
        if (ki9Var != null) {
            return ki9Var.a;
        }
        f.getClass();
        return (rk6) f;
    }

    public final rk6 h() {
        rk6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = ny.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            rk6 rk6Var = (rk6) objectVolatile;
            if (!rk6Var.i()) {
                return rk6Var;
            }
            objectVolatile = ny.a.getObjectVolatile(rk6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof ki9;
    }

    public String toString() {
        return new qk6(this, lb3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + lb3.a(this);
    }
}
