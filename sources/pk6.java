// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class pk6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(pk6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(pk6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(pk6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(pk6 pk6Var, int i) {
        pk6 pk6Var2;
        pk6 pk6Var3;
        while (true) {
            pk6 h = this.h();
            if (h instanceof xd6) {
                return (((xd6) h).d & i) == 0 && h.c(pk6Var, i);
            }
            Unsafe unsafe = cy.a;
            unsafe.putObjectVolatile(pk6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(pk6Var, j, this);
            while (true) {
                Unsafe unsafe2 = cy.a;
                pk6Var2 = this;
                pk6Var3 = pk6Var;
                if (unsafe2.compareAndSwapObject(h, a, pk6Var2, pk6Var3)) {
                    pk6Var3.e(pk6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != pk6Var2) {
                    break;
                }
                this = pk6Var2;
                pk6Var = pk6Var3;
            }
            this = pk6Var2;
            pk6Var = pk6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pk6 d() {
        pk6 pk6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = cy.a;
            long j = b;
            pk6 pk6Var2 = (pk6) unsafe2.getObjectVolatile(this, j);
            pk6 pk6Var3 = null;
            pk6 pk6Var4 = pk6Var2;
            while (pk6Var4 != null) {
                Unsafe unsafe3 = cy.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(pk6Var4, j2);
                if (objectVolatile != this) {
                    pk6 pk6Var5 = pk6Var2;
                    pk6Var = this;
                    if (pk6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof fj9)) {
                        objectVolatile.getClass();
                        pk6Var3 = pk6Var4;
                        pk6Var4 = (pk6) objectVolatile;
                    } else if (pk6Var3 != null) {
                        pk6 pk6Var6 = ((fj9) objectVolatile).a;
                        do {
                            pk6 pk6Var7 = pk6Var4;
                            unsafe = cy.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(pk6Var3, a, pk6Var7, pk6Var6);
                            pk6Var4 = pk6Var7;
                            if (compareAndSwapObject) {
                                this = pk6Var;
                                pk6Var4 = pk6Var3;
                                pk6Var2 = pk6Var5;
                                pk6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(pk6Var3, j2) == pk6Var4);
                    } else {
                        if (pk6Var4 == null) {
                            pfc.e();
                            return null;
                        }
                        pk6Var4 = (pk6) unsafe3.getObjectVolatile(pk6Var4, j);
                    }
                    this = pk6Var;
                    pk6Var2 = pk6Var5;
                } else {
                    if (pk6Var2 == pk6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = cy.a;
                        pk6 pk6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(pk6Var8, b, pk6Var2, pk6Var4);
                        pk6 pk6Var9 = pk6Var2;
                        pk6Var = pk6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(pk6Var, j) == pk6Var9) {
                            this = pk6Var;
                            pk6Var2 = pk6Var9;
                        }
                    }
                }
                this = pk6Var;
            }
            pfc.e();
            return null;
        }
    }

    public final void e(pk6 pk6Var) {
        pk6 pk6Var2;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            pk6 pk6Var3 = (pk6) unsafe.getObjectVolatile(pk6Var, j);
            if (this.f() != pk6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                pk6Var2 = this;
                pk6 pk6Var4 = pk6Var;
                if (unsafe2.compareAndSwapObject(pk6Var4, b, pk6Var3, pk6Var2)) {
                    if (pk6Var2.i()) {
                        pk6Var4.d();
                        return;
                    }
                    return;
                } else {
                    pk6Var = pk6Var4;
                    if (unsafe2.getObjectVolatile(pk6Var4, j) != pk6Var3) {
                        break;
                    } else {
                        this = pk6Var2;
                    }
                }
            }
            this = pk6Var2;
        }
    }

    public final Object f() {
        return cy.a.getObjectVolatile(this, a);
    }

    public final pk6 g() {
        Object f = f();
        fj9 fj9Var = f instanceof fj9 ? (fj9) f : null;
        if (fj9Var != null) {
            return fj9Var.a;
        }
        f.getClass();
        return (pk6) f;
    }

    public final pk6 h() {
        pk6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = cy.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            pk6 pk6Var = (pk6) objectVolatile;
            if (!pk6Var.i()) {
                return pk6Var;
            }
            objectVolatile = cy.a.getObjectVolatile(pk6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof fj9;
    }

    public String toString() {
        return new ok6(this, gc3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + gc3.a(this);
    }
}
