// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class dl6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(dl6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(dl6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(dl6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(dl6 dl6Var, int i) {
        dl6 dl6Var2;
        dl6 dl6Var3;
        while (true) {
            dl6 h = this.h();
            if (h instanceof le6) {
                return (((le6) h).d & i) == 0 && h.c(dl6Var, i);
            }
            Unsafe unsafe = cy.a;
            unsafe.putObjectVolatile(dl6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(dl6Var, j, this);
            while (true) {
                Unsafe unsafe2 = cy.a;
                dl6Var2 = this;
                dl6Var3 = dl6Var;
                if (unsafe2.compareAndSwapObject(h, a, dl6Var2, dl6Var3)) {
                    dl6Var3.e(dl6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != dl6Var2) {
                    break;
                }
                this = dl6Var2;
                dl6Var = dl6Var3;
            }
            this = dl6Var2;
            dl6Var = dl6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dl6 d() {
        dl6 dl6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = cy.a;
            long j = b;
            dl6 dl6Var2 = (dl6) unsafe2.getObjectVolatile(this, j);
            dl6 dl6Var3 = null;
            dl6 dl6Var4 = dl6Var2;
            while (dl6Var4 != null) {
                Unsafe unsafe3 = cy.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(dl6Var4, j2);
                if (objectVolatile != this) {
                    dl6 dl6Var5 = dl6Var2;
                    dl6Var = this;
                    if (dl6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof cl9)) {
                        objectVolatile.getClass();
                        dl6Var3 = dl6Var4;
                        dl6Var4 = (dl6) objectVolatile;
                    } else if (dl6Var3 != null) {
                        dl6 dl6Var6 = ((cl9) objectVolatile).a;
                        do {
                            dl6 dl6Var7 = dl6Var4;
                            unsafe = cy.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(dl6Var3, a, dl6Var7, dl6Var6);
                            dl6Var4 = dl6Var7;
                            if (compareAndSwapObject) {
                                this = dl6Var;
                                dl6Var4 = dl6Var3;
                                dl6Var2 = dl6Var5;
                                dl6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(dl6Var3, j2) == dl6Var4);
                    } else {
                        if (dl6Var4 == null) {
                            xhc.e();
                            return null;
                        }
                        dl6Var4 = (dl6) unsafe3.getObjectVolatile(dl6Var4, j);
                    }
                    this = dl6Var;
                    dl6Var2 = dl6Var5;
                } else {
                    if (dl6Var2 == dl6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = cy.a;
                        dl6 dl6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(dl6Var8, b, dl6Var2, dl6Var4);
                        dl6 dl6Var9 = dl6Var2;
                        dl6Var = dl6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(dl6Var, j) == dl6Var9) {
                            this = dl6Var;
                            dl6Var2 = dl6Var9;
                        }
                    }
                }
                this = dl6Var;
            }
            xhc.e();
            return null;
        }
    }

    public final void e(dl6 dl6Var) {
        dl6 dl6Var2;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            dl6 dl6Var3 = (dl6) unsafe.getObjectVolatile(dl6Var, j);
            if (this.f() != dl6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                dl6Var2 = this;
                dl6 dl6Var4 = dl6Var;
                if (unsafe2.compareAndSwapObject(dl6Var4, b, dl6Var3, dl6Var2)) {
                    if (dl6Var2.i()) {
                        dl6Var4.d();
                        return;
                    }
                    return;
                } else {
                    dl6Var = dl6Var4;
                    if (unsafe2.getObjectVolatile(dl6Var4, j) != dl6Var3) {
                        break;
                    } else {
                        this = dl6Var2;
                    }
                }
            }
            this = dl6Var2;
        }
    }

    public final Object f() {
        return cy.a.getObjectVolatile(this, a);
    }

    public final dl6 g() {
        Object f = f();
        cl9 cl9Var = f instanceof cl9 ? (cl9) f : null;
        if (cl9Var != null) {
            return cl9Var.a;
        }
        f.getClass();
        return (dl6) f;
    }

    public final dl6 h() {
        dl6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = cy.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            dl6 dl6Var = (dl6) objectVolatile;
            if (!dl6Var.i()) {
                return dl6Var;
            }
            objectVolatile = cy.a.getObjectVolatile(dl6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof cl9;
    }

    public String toString() {
        return new cl6(this, bc3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + bc3.a(this);
    }
}
