// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class uf6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = fy.a;
        a = unsafe.objectFieldOffset(uf6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(uf6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(uf6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(uf6 uf6Var, int i) {
        uf6 uf6Var2;
        uf6 uf6Var3;
        while (true) {
            uf6 h = this.h();
            if (h instanceof e96) {
                return (((e96) h).d & i) == 0 && h.c(uf6Var, i);
            }
            Unsafe unsafe = fy.a;
            unsafe.putObjectVolatile(uf6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(uf6Var, j, this);
            while (true) {
                Unsafe unsafe2 = fy.a;
                uf6Var2 = this;
                uf6Var3 = uf6Var;
                if (unsafe2.compareAndSwapObject(h, a, uf6Var2, uf6Var3)) {
                    uf6Var3.e(uf6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != uf6Var2) {
                    break;
                }
                this = uf6Var2;
                uf6Var = uf6Var3;
            }
            this = uf6Var2;
            uf6Var = uf6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final uf6 d() {
        uf6 uf6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = fy.a;
            long j = b;
            uf6 uf6Var2 = (uf6) unsafe2.getObjectVolatile(this, j);
            uf6 uf6Var3 = null;
            uf6 uf6Var4 = uf6Var2;
            while (uf6Var4 != null) {
                Unsafe unsafe3 = fy.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(uf6Var4, j2);
                if (objectVolatile != this) {
                    uf6 uf6Var5 = uf6Var2;
                    uf6Var = this;
                    if (uf6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof xc9)) {
                        objectVolatile.getClass();
                        uf6Var3 = uf6Var4;
                        uf6Var4 = (uf6) objectVolatile;
                    } else if (uf6Var3 != null) {
                        uf6 uf6Var6 = ((xc9) objectVolatile).a;
                        do {
                            uf6 uf6Var7 = uf6Var4;
                            unsafe = fy.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(uf6Var3, a, uf6Var7, uf6Var6);
                            uf6Var4 = uf6Var7;
                            if (compareAndSwapObject) {
                                this = uf6Var;
                                uf6Var4 = uf6Var3;
                                uf6Var2 = uf6Var5;
                                uf6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(uf6Var3, j2) == uf6Var4);
                    } else {
                        if (uf6Var4 == null) {
                            xjc.d();
                            return null;
                        }
                        uf6Var4 = (uf6) unsafe3.getObjectVolatile(uf6Var4, j);
                    }
                    this = uf6Var;
                    uf6Var2 = uf6Var5;
                } else {
                    if (uf6Var2 == uf6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = fy.a;
                        uf6 uf6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(uf6Var8, b, uf6Var2, uf6Var4);
                        uf6 uf6Var9 = uf6Var2;
                        uf6Var = uf6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(uf6Var, j) == uf6Var9) {
                            this = uf6Var;
                            uf6Var2 = uf6Var9;
                        }
                    }
                }
                this = uf6Var;
            }
            xjc.d();
            return null;
        }
    }

    public final void e(uf6 uf6Var) {
        uf6 uf6Var2;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = b;
            uf6 uf6Var3 = (uf6) unsafe.getObjectVolatile(uf6Var, j);
            if (this.f() != uf6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = fy.a;
                uf6Var2 = this;
                uf6 uf6Var4 = uf6Var;
                if (unsafe2.compareAndSwapObject(uf6Var4, b, uf6Var3, uf6Var2)) {
                    if (uf6Var2.i()) {
                        uf6Var4.d();
                        return;
                    }
                    return;
                } else {
                    uf6Var = uf6Var4;
                    if (unsafe2.getObjectVolatile(uf6Var4, j) != uf6Var3) {
                        break;
                    } else {
                        this = uf6Var2;
                    }
                }
            }
            this = uf6Var2;
        }
    }

    public final Object f() {
        return fy.a.getObjectVolatile(this, a);
    }

    public final uf6 g() {
        Object f = f();
        xc9 xc9Var = f instanceof xc9 ? (xc9) f : null;
        if (xc9Var != null) {
            return xc9Var.a;
        }
        f.getClass();
        return (uf6) f;
    }

    public final uf6 h() {
        uf6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = fy.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            uf6 uf6Var = (uf6) objectVolatile;
            if (!uf6Var.i()) {
                return uf6Var;
            }
            objectVolatile = fy.a.getObjectVolatile(uf6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof xc9;
    }

    public String toString() {
        return new tf6(this, ta3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + ta3.a(this);
    }
}
