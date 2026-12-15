// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class rk6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(rk6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(rk6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(rk6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(rk6 rk6Var, int i) {
        rk6 rk6Var2;
        rk6 rk6Var3;
        while (true) {
            rk6 h = this.h();
            if (h instanceof zd6) {
                return (((zd6) h).d & i) == 0 && h.c(rk6Var, i);
            }
            Unsafe unsafe = cy.a;
            unsafe.putObjectVolatile(rk6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(rk6Var, j, this);
            while (true) {
                Unsafe unsafe2 = cy.a;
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
            Unsafe unsafe2 = cy.a;
            long j = b;
            rk6 rk6Var2 = (rk6) unsafe2.getObjectVolatile(this, j);
            rk6 rk6Var3 = null;
            rk6 rk6Var4 = rk6Var2;
            while (rk6Var4 != null) {
                Unsafe unsafe3 = cy.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(rk6Var4, j2);
                if (objectVolatile != this) {
                    rk6 rk6Var5 = rk6Var2;
                    rk6Var = this;
                    if (rk6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof hj9)) {
                        objectVolatile.getClass();
                        rk6Var3 = rk6Var4;
                        rk6Var4 = (rk6) objectVolatile;
                    } else if (rk6Var3 != null) {
                        rk6 rk6Var6 = ((hj9) objectVolatile).a;
                        do {
                            rk6 rk6Var7 = rk6Var4;
                            unsafe = cy.a;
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
                            rfc.e();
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
                        Unsafe unsafe4 = cy.a;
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
            rfc.e();
            return null;
        }
    }

    public final void e(rk6 rk6Var) {
        rk6 rk6Var2;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            rk6 rk6Var3 = (rk6) unsafe.getObjectVolatile(rk6Var, j);
            if (this.f() != rk6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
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
        return cy.a.getObjectVolatile(this, a);
    }

    public final rk6 g() {
        Object f = f();
        hj9 hj9Var = f instanceof hj9 ? (hj9) f : null;
        if (hj9Var != null) {
            return hj9Var.a;
        }
        f.getClass();
        return (rk6) f;
    }

    public final rk6 h() {
        rk6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = cy.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            rk6 rk6Var = (rk6) objectVolatile;
            if (!rk6Var.i()) {
                return rk6Var;
            }
            objectVolatile = cy.a.getObjectVolatile(rk6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof hj9;
    }

    public String toString() {
        return new qk6(this, gc3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + gc3.a(this);
    }
}
