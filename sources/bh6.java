// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class bh6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = dx.a;
        a = unsafe.objectFieldOffset(bh6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(bh6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(bh6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(bh6 bh6Var, int i) {
        bh6 bh6Var2;
        bh6 bh6Var3;
        while (true) {
            bh6 h = this.h();
            if (h instanceof ka6) {
                return (((ka6) h).d & i) == 0 && h.c(bh6Var, i);
            }
            Unsafe unsafe = dx.a;
            unsafe.putObjectVolatile(bh6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(bh6Var, j, this);
            while (true) {
                Unsafe unsafe2 = dx.a;
                bh6Var2 = this;
                bh6Var3 = bh6Var;
                if (unsafe2.compareAndSwapObject(h, a, bh6Var2, bh6Var3)) {
                    bh6Var3.e(bh6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != bh6Var2) {
                    break;
                }
                this = bh6Var2;
                bh6Var = bh6Var3;
            }
            this = bh6Var2;
            bh6Var = bh6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bh6 d() {
        bh6 bh6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = dx.a;
            long j = b;
            bh6 bh6Var2 = (bh6) unsafe2.getObjectVolatile(this, j);
            bh6 bh6Var3 = null;
            bh6 bh6Var4 = bh6Var2;
            while (bh6Var4 != null) {
                Unsafe unsafe3 = dx.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(bh6Var4, j2);
                if (objectVolatile != this) {
                    bh6 bh6Var5 = bh6Var2;
                    bh6Var = this;
                    if (bh6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof ze9)) {
                        objectVolatile.getClass();
                        bh6Var3 = bh6Var4;
                        bh6Var4 = (bh6) objectVolatile;
                    } else if (bh6Var3 != null) {
                        bh6 bh6Var6 = ((ze9) objectVolatile).a;
                        do {
                            bh6 bh6Var7 = bh6Var4;
                            unsafe = dx.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(bh6Var3, a, bh6Var7, bh6Var6);
                            bh6Var4 = bh6Var7;
                            if (compareAndSwapObject) {
                                this = bh6Var;
                                bh6Var4 = bh6Var3;
                                bh6Var2 = bh6Var5;
                                bh6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(bh6Var3, j2) == bh6Var4);
                    } else {
                        if (bh6Var4 == null) {
                            nic.d();
                            return null;
                        }
                        bh6Var4 = (bh6) unsafe3.getObjectVolatile(bh6Var4, j);
                    }
                    this = bh6Var;
                    bh6Var2 = bh6Var5;
                } else {
                    if (bh6Var2 == bh6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = dx.a;
                        bh6 bh6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(bh6Var8, b, bh6Var2, bh6Var4);
                        bh6 bh6Var9 = bh6Var2;
                        bh6Var = bh6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(bh6Var, j) == bh6Var9) {
                            this = bh6Var;
                            bh6Var2 = bh6Var9;
                        }
                    }
                }
                this = bh6Var;
            }
            nic.d();
            return null;
        }
    }

    public final void e(bh6 bh6Var) {
        bh6 bh6Var2;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = b;
            bh6 bh6Var3 = (bh6) unsafe.getObjectVolatile(bh6Var, j);
            if (this.f() != bh6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = dx.a;
                bh6Var2 = this;
                bh6 bh6Var4 = bh6Var;
                if (unsafe2.compareAndSwapObject(bh6Var4, b, bh6Var3, bh6Var2)) {
                    if (bh6Var2.i()) {
                        bh6Var4.d();
                        return;
                    }
                    return;
                } else {
                    bh6Var = bh6Var4;
                    if (unsafe2.getObjectVolatile(bh6Var4, j) != bh6Var3) {
                        break;
                    } else {
                        this = bh6Var2;
                    }
                }
            }
            this = bh6Var2;
        }
    }

    public final Object f() {
        return dx.a.getObjectVolatile(this, a);
    }

    public final bh6 g() {
        Object f = f();
        ze9 ze9Var = f instanceof ze9 ? (ze9) f : null;
        if (ze9Var != null) {
            return ze9Var.a;
        }
        f.getClass();
        return (bh6) f;
    }

    public final bh6 h() {
        bh6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = dx.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            bh6 bh6Var = (bh6) objectVolatile;
            if (!bh6Var.i()) {
                return bh6Var;
            }
            objectVolatile = dx.a.getObjectVolatile(bh6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof ze9;
    }

    public String toString() {
        return new ah6(this, ra3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + ra3.a(this);
    }
}
