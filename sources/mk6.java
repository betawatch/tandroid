// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class mk6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(mk6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(mk6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(mk6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(mk6 mk6Var, int i) {
        mk6 mk6Var2;
        mk6 mk6Var3;
        while (true) {
            mk6 h = this.h();
            if (h instanceof ud6) {
                return (((ud6) h).d & i) == 0 && h.c(mk6Var, i);
            }
            Unsafe unsafe = cy.a;
            unsafe.putObjectVolatile(mk6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(mk6Var, j, this);
            while (true) {
                Unsafe unsafe2 = cy.a;
                mk6Var2 = this;
                mk6Var3 = mk6Var;
                if (unsafe2.compareAndSwapObject(h, a, mk6Var2, mk6Var3)) {
                    mk6Var3.e(mk6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != mk6Var2) {
                    break;
                }
                this = mk6Var2;
                mk6Var = mk6Var3;
            }
            this = mk6Var2;
            mk6Var = mk6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mk6 d() {
        mk6 mk6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = cy.a;
            long j = b;
            mk6 mk6Var2 = (mk6) unsafe2.getObjectVolatile(this, j);
            mk6 mk6Var3 = null;
            mk6 mk6Var4 = mk6Var2;
            while (mk6Var4 != null) {
                Unsafe unsafe3 = cy.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(mk6Var4, j2);
                if (objectVolatile != this) {
                    mk6 mk6Var5 = mk6Var2;
                    mk6Var = this;
                    if (mk6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof bj9)) {
                        objectVolatile.getClass();
                        mk6Var3 = mk6Var4;
                        mk6Var4 = (mk6) objectVolatile;
                    } else if (mk6Var3 != null) {
                        mk6 mk6Var6 = ((bj9) objectVolatile).a;
                        do {
                            mk6 mk6Var7 = mk6Var4;
                            unsafe = cy.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(mk6Var3, a, mk6Var7, mk6Var6);
                            mk6Var4 = mk6Var7;
                            if (compareAndSwapObject) {
                                this = mk6Var;
                                mk6Var4 = mk6Var3;
                                mk6Var2 = mk6Var5;
                                mk6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(mk6Var3, j2) == mk6Var4);
                    } else {
                        if (mk6Var4 == null) {
                            gfc.e();
                            return null;
                        }
                        mk6Var4 = (mk6) unsafe3.getObjectVolatile(mk6Var4, j);
                    }
                    this = mk6Var;
                    mk6Var2 = mk6Var5;
                } else {
                    if (mk6Var2 == mk6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = cy.a;
                        mk6 mk6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(mk6Var8, b, mk6Var2, mk6Var4);
                        mk6 mk6Var9 = mk6Var2;
                        mk6Var = mk6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(mk6Var, j) == mk6Var9) {
                            this = mk6Var;
                            mk6Var2 = mk6Var9;
                        }
                    }
                }
                this = mk6Var;
            }
            gfc.e();
            return null;
        }
    }

    public final void e(mk6 mk6Var) {
        mk6 mk6Var2;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            mk6 mk6Var3 = (mk6) unsafe.getObjectVolatile(mk6Var, j);
            if (this.f() != mk6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                mk6Var2 = this;
                mk6 mk6Var4 = mk6Var;
                if (unsafe2.compareAndSwapObject(mk6Var4, b, mk6Var3, mk6Var2)) {
                    if (mk6Var2.i()) {
                        mk6Var4.d();
                        return;
                    }
                    return;
                } else {
                    mk6Var = mk6Var4;
                    if (unsafe2.getObjectVolatile(mk6Var4, j) != mk6Var3) {
                        break;
                    } else {
                        this = mk6Var2;
                    }
                }
            }
            this = mk6Var2;
        }
    }

    public final Object f() {
        return cy.a.getObjectVolatile(this, a);
    }

    public final mk6 g() {
        Object f = f();
        bj9 bj9Var = f instanceof bj9 ? (bj9) f : null;
        if (bj9Var != null) {
            return bj9Var.a;
        }
        f.getClass();
        return (mk6) f;
    }

    public final mk6 h() {
        mk6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = cy.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            mk6 mk6Var = (mk6) objectVolatile;
            if (!mk6Var.i()) {
                return mk6Var;
            }
            objectVolatile = cy.a.getObjectVolatile(mk6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof bj9;
    }

    public String toString() {
        return new lk6(this, gc3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + gc3.a(this);
    }
}
