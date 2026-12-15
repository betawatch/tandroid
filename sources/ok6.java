// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ok6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(ok6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(ok6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(ok6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(ok6 ok6Var, int i) {
        ok6 ok6Var2;
        ok6 ok6Var3;
        while (true) {
            ok6 h = this.h();
            if (h instanceof wd6) {
                return (((wd6) h).d & i) == 0 && h.c(ok6Var, i);
            }
            Unsafe unsafe = cy.a;
            unsafe.putObjectVolatile(ok6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(ok6Var, j, this);
            while (true) {
                Unsafe unsafe2 = cy.a;
                ok6Var2 = this;
                ok6Var3 = ok6Var;
                if (unsafe2.compareAndSwapObject(h, a, ok6Var2, ok6Var3)) {
                    ok6Var3.e(ok6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != ok6Var2) {
                    break;
                }
                this = ok6Var2;
                ok6Var = ok6Var3;
            }
            this = ok6Var2;
            ok6Var = ok6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ok6 d() {
        ok6 ok6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = cy.a;
            long j = b;
            ok6 ok6Var2 = (ok6) unsafe2.getObjectVolatile(this, j);
            ok6 ok6Var3 = null;
            ok6 ok6Var4 = ok6Var2;
            while (ok6Var4 != null) {
                Unsafe unsafe3 = cy.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(ok6Var4, j2);
                if (objectVolatile != this) {
                    ok6 ok6Var5 = ok6Var2;
                    ok6Var = this;
                    if (ok6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof ej9)) {
                        objectVolatile.getClass();
                        ok6Var3 = ok6Var4;
                        ok6Var4 = (ok6) objectVolatile;
                    } else if (ok6Var3 != null) {
                        ok6 ok6Var6 = ((ej9) objectVolatile).a;
                        do {
                            ok6 ok6Var7 = ok6Var4;
                            unsafe = cy.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(ok6Var3, a, ok6Var7, ok6Var6);
                            ok6Var4 = ok6Var7;
                            if (compareAndSwapObject) {
                                this = ok6Var;
                                ok6Var4 = ok6Var3;
                                ok6Var2 = ok6Var5;
                                ok6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(ok6Var3, j2) == ok6Var4);
                    } else {
                        if (ok6Var4 == null) {
                            nfc.e();
                            return null;
                        }
                        ok6Var4 = (ok6) unsafe3.getObjectVolatile(ok6Var4, j);
                    }
                    this = ok6Var;
                    ok6Var2 = ok6Var5;
                } else {
                    if (ok6Var2 == ok6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = cy.a;
                        ok6 ok6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(ok6Var8, b, ok6Var2, ok6Var4);
                        ok6 ok6Var9 = ok6Var2;
                        ok6Var = ok6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(ok6Var, j) == ok6Var9) {
                            this = ok6Var;
                            ok6Var2 = ok6Var9;
                        }
                    }
                }
                this = ok6Var;
            }
            nfc.e();
            return null;
        }
    }

    public final void e(ok6 ok6Var) {
        ok6 ok6Var2;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            ok6 ok6Var3 = (ok6) unsafe.getObjectVolatile(ok6Var, j);
            if (this.f() != ok6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                ok6Var2 = this;
                ok6 ok6Var4 = ok6Var;
                if (unsafe2.compareAndSwapObject(ok6Var4, b, ok6Var3, ok6Var2)) {
                    if (ok6Var2.i()) {
                        ok6Var4.d();
                        return;
                    }
                    return;
                } else {
                    ok6Var = ok6Var4;
                    if (unsafe2.getObjectVolatile(ok6Var4, j) != ok6Var3) {
                        break;
                    } else {
                        this = ok6Var2;
                    }
                }
            }
            this = ok6Var2;
        }
    }

    public final Object f() {
        return cy.a.getObjectVolatile(this, a);
    }

    public final ok6 g() {
        Object f = f();
        ej9 ej9Var = f instanceof ej9 ? (ej9) f : null;
        if (ej9Var != null) {
            return ej9Var.a;
        }
        f.getClass();
        return (ok6) f;
    }

    public final ok6 h() {
        ok6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = cy.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            ok6 ok6Var = (ok6) objectVolatile;
            if (!ok6Var.i()) {
                return ok6Var;
            }
            objectVolatile = cy.a.getObjectVolatile(ok6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof ej9;
    }

    public String toString() {
        return new nk6(this, gc3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + gc3.a(this);
    }
}
