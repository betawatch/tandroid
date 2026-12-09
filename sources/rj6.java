// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class rj6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(rj6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(rj6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(rj6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(rj6 rj6Var, int i) {
        rj6 rj6Var2;
        rj6 rj6Var3;
        while (true) {
            rj6 h = this.h();
            if (h instanceof zc6) {
                return (((zc6) h).d & i) == 0 && h.c(rj6Var, i);
            }
            Unsafe unsafe = cy.a;
            unsafe.putObjectVolatile(rj6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(rj6Var, j, this);
            while (true) {
                Unsafe unsafe2 = cy.a;
                rj6Var2 = this;
                rj6Var3 = rj6Var;
                if (unsafe2.compareAndSwapObject(h, a, rj6Var2, rj6Var3)) {
                    rj6Var3.e(rj6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != rj6Var2) {
                    break;
                }
                this = rj6Var2;
                rj6Var = rj6Var3;
            }
            this = rj6Var2;
            rj6Var = rj6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rj6 d() {
        rj6 rj6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = cy.a;
            long j = b;
            rj6 rj6Var2 = (rj6) unsafe2.getObjectVolatile(this, j);
            rj6 rj6Var3 = null;
            rj6 rj6Var4 = rj6Var2;
            while (rj6Var4 != null) {
                Unsafe unsafe3 = cy.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(rj6Var4, j2);
                if (objectVolatile != this) {
                    rj6 rj6Var5 = rj6Var2;
                    rj6Var = this;
                    if (rj6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof ii9)) {
                        objectVolatile.getClass();
                        rj6Var3 = rj6Var4;
                        rj6Var4 = (rj6) objectVolatile;
                    } else if (rj6Var3 != null) {
                        rj6 rj6Var6 = ((ii9) objectVolatile).a;
                        do {
                            rj6 rj6Var7 = rj6Var4;
                            unsafe = cy.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(rj6Var3, a, rj6Var7, rj6Var6);
                            rj6Var4 = rj6Var7;
                            if (compareAndSwapObject) {
                                this = rj6Var;
                                rj6Var4 = rj6Var3;
                                rj6Var2 = rj6Var5;
                                rj6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(rj6Var3, j2) == rj6Var4);
                    } else {
                        if (rj6Var4 == null) {
                            ffc.d();
                            return null;
                        }
                        rj6Var4 = (rj6) unsafe3.getObjectVolatile(rj6Var4, j);
                    }
                    this = rj6Var;
                    rj6Var2 = rj6Var5;
                } else {
                    if (rj6Var2 == rj6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = cy.a;
                        rj6 rj6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(rj6Var8, b, rj6Var2, rj6Var4);
                        rj6 rj6Var9 = rj6Var2;
                        rj6Var = rj6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(rj6Var, j) == rj6Var9) {
                            this = rj6Var;
                            rj6Var2 = rj6Var9;
                        }
                    }
                }
                this = rj6Var;
            }
            ffc.d();
            return null;
        }
    }

    public final void e(rj6 rj6Var) {
        rj6 rj6Var2;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            rj6 rj6Var3 = (rj6) unsafe.getObjectVolatile(rj6Var, j);
            if (this.f() != rj6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                rj6Var2 = this;
                rj6 rj6Var4 = rj6Var;
                if (unsafe2.compareAndSwapObject(rj6Var4, b, rj6Var3, rj6Var2)) {
                    if (rj6Var2.i()) {
                        rj6Var4.d();
                        return;
                    }
                    return;
                } else {
                    rj6Var = rj6Var4;
                    if (unsafe2.getObjectVolatile(rj6Var4, j) != rj6Var3) {
                        break;
                    } else {
                        this = rj6Var2;
                    }
                }
            }
            this = rj6Var2;
        }
    }

    public final Object f() {
        return cy.a.getObjectVolatile(this, a);
    }

    public final rj6 g() {
        Object f = f();
        ii9 ii9Var = f instanceof ii9 ? (ii9) f : null;
        if (ii9Var != null) {
            return ii9Var.a;
        }
        f.getClass();
        return (rj6) f;
    }

    public final rj6 h() {
        rj6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = cy.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            rj6 rj6Var = (rj6) objectVolatile;
            if (!rj6Var.i()) {
                return rj6Var;
            }
            objectVolatile = cy.a.getObjectVolatile(rj6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof ii9;
    }

    public String toString() {
        return new qj6(this, ub3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + ub3.a(this);
    }
}
