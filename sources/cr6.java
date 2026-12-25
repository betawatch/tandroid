// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class cr6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = ez.a;
        a = unsafe.objectFieldOffset(cr6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(cr6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(cr6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(cr6 cr6Var, int i) {
        cr6 cr6Var2;
        cr6 cr6Var3;
        while (true) {
            cr6 h = this.h();
            if (h instanceof kk6) {
                return (((kk6) h).d & i) == 0 && h.c(cr6Var, i);
            }
            Unsafe unsafe = ez.a;
            unsafe.putObjectVolatile(cr6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(cr6Var, j, this);
            while (true) {
                Unsafe unsafe2 = ez.a;
                cr6Var2 = this;
                cr6Var3 = cr6Var;
                if (unsafe2.compareAndSwapObject(h, a, cr6Var2, cr6Var3)) {
                    cr6Var3.e(cr6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != cr6Var2) {
                    break;
                }
                this = cr6Var2;
                cr6Var = cr6Var3;
            }
            this = cr6Var2;
            cr6Var = cr6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cr6 d() {
        cr6 cr6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = ez.a;
            long j = b;
            cr6 cr6Var2 = (cr6) unsafe2.getObjectVolatile(this, j);
            cr6 cr6Var3 = null;
            cr6 cr6Var4 = cr6Var2;
            while (cr6Var4 != null) {
                Unsafe unsafe3 = ez.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(cr6Var4, j2);
                if (objectVolatile != this) {
                    cr6 cr6Var5 = cr6Var2;
                    cr6Var = this;
                    if (cr6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof vq9)) {
                        objectVolatile.getClass();
                        cr6Var3 = cr6Var4;
                        cr6Var4 = (cr6) objectVolatile;
                    } else if (cr6Var3 != null) {
                        cr6 cr6Var6 = ((vq9) objectVolatile).a;
                        do {
                            cr6 cr6Var7 = cr6Var4;
                            unsafe = ez.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(cr6Var3, a, cr6Var7, cr6Var6);
                            cr6Var4 = cr6Var7;
                            if (compareAndSwapObject) {
                                this = cr6Var;
                                cr6Var4 = cr6Var3;
                                cr6Var2 = cr6Var5;
                                cr6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(cr6Var3, j2) == cr6Var4);
                    } else {
                        if (cr6Var4 == null) {
                            qac.n();
                            return null;
                        }
                        cr6Var4 = (cr6) unsafe3.getObjectVolatile(cr6Var4, j);
                    }
                    this = cr6Var;
                    cr6Var2 = cr6Var5;
                } else {
                    if (cr6Var2 == cr6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = ez.a;
                        cr6 cr6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(cr6Var8, b, cr6Var2, cr6Var4);
                        cr6 cr6Var9 = cr6Var2;
                        cr6Var = cr6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(cr6Var, j) == cr6Var9) {
                            this = cr6Var;
                            cr6Var2 = cr6Var9;
                        }
                    }
                }
                this = cr6Var;
            }
            qac.n();
            return null;
        }
    }

    public final void e(cr6 cr6Var) {
        cr6 cr6Var2;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = b;
            cr6 cr6Var3 = (cr6) unsafe.getObjectVolatile(cr6Var, j);
            if (this.f() != cr6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ez.a;
                cr6Var2 = this;
                cr6 cr6Var4 = cr6Var;
                if (unsafe2.compareAndSwapObject(cr6Var4, b, cr6Var3, cr6Var2)) {
                    if (cr6Var2.i()) {
                        cr6Var4.d();
                        return;
                    }
                    return;
                } else {
                    cr6Var = cr6Var4;
                    if (unsafe2.getObjectVolatile(cr6Var4, j) != cr6Var3) {
                        break;
                    } else {
                        this = cr6Var2;
                    }
                }
            }
            this = cr6Var2;
        }
    }

    public final Object f() {
        return ez.a.getObjectVolatile(this, a);
    }

    public final cr6 g() {
        Object f = f();
        vq9 vq9Var = f instanceof vq9 ? (vq9) f : null;
        if (vq9Var != null) {
            return vq9Var.a;
        }
        f.getClass();
        return (cr6) f;
    }

    public final cr6 h() {
        cr6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = ez.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            cr6 cr6Var = (cr6) objectVolatile;
            if (!cr6Var.i()) {
                return cr6Var;
            }
            objectVolatile = ez.a.getObjectVolatile(cr6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof vq9;
    }

    public String toString() {
        return new br6(this, oe3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + oe3.a(this);
    }
}
