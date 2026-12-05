// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class hi6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = rx.a;
        a = unsafe.objectFieldOffset(hi6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(hi6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(hi6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(hi6 hi6Var, int i) {
        hi6 hi6Var2;
        hi6 hi6Var3;
        while (true) {
            hi6 h = this.h();
            if (h instanceof pb6) {
                return (((pb6) h).d & i) == 0 && h.c(hi6Var, i);
            }
            Unsafe unsafe = rx.a;
            unsafe.putObjectVolatile(hi6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(hi6Var, j, this);
            while (true) {
                Unsafe unsafe2 = rx.a;
                hi6Var2 = this;
                hi6Var3 = hi6Var;
                if (unsafe2.compareAndSwapObject(h, a, hi6Var2, hi6Var3)) {
                    hi6Var3.e(hi6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != hi6Var2) {
                    break;
                }
                this = hi6Var2;
                hi6Var = hi6Var3;
            }
            this = hi6Var2;
            hi6Var = hi6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hi6 d() {
        hi6 hi6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = rx.a;
            long j = b;
            hi6 hi6Var2 = (hi6) unsafe2.getObjectVolatile(this, j);
            hi6 hi6Var3 = null;
            hi6 hi6Var4 = hi6Var2;
            while (hi6Var4 != null) {
                Unsafe unsafe3 = rx.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(hi6Var4, j2);
                if (objectVolatile != this) {
                    hi6 hi6Var5 = hi6Var2;
                    hi6Var = this;
                    if (hi6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof ug9)) {
                        objectVolatile.getClass();
                        hi6Var3 = hi6Var4;
                        hi6Var4 = (hi6) objectVolatile;
                    } else if (hi6Var3 != null) {
                        hi6 hi6Var6 = ((ug9) objectVolatile).a;
                        do {
                            hi6 hi6Var7 = hi6Var4;
                            unsafe = rx.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(hi6Var3, a, hi6Var7, hi6Var6);
                            hi6Var4 = hi6Var7;
                            if (compareAndSwapObject) {
                                this = hi6Var;
                                hi6Var4 = hi6Var3;
                                hi6Var2 = hi6Var5;
                                hi6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(hi6Var3, j2) == hi6Var4);
                    } else {
                        if (hi6Var4 == null) {
                            ucc.d();
                            return null;
                        }
                        hi6Var4 = (hi6) unsafe3.getObjectVolatile(hi6Var4, j);
                    }
                    this = hi6Var;
                    hi6Var2 = hi6Var5;
                } else {
                    if (hi6Var2 == hi6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = rx.a;
                        hi6 hi6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(hi6Var8, b, hi6Var2, hi6Var4);
                        hi6 hi6Var9 = hi6Var2;
                        hi6Var = hi6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(hi6Var, j) == hi6Var9) {
                            this = hi6Var;
                            hi6Var2 = hi6Var9;
                        }
                    }
                }
                this = hi6Var;
            }
            ucc.d();
            return null;
        }
    }

    public final void e(hi6 hi6Var) {
        hi6 hi6Var2;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = b;
            hi6 hi6Var3 = (hi6) unsafe.getObjectVolatile(hi6Var, j);
            if (this.f() != hi6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = rx.a;
                hi6Var2 = this;
                hi6 hi6Var4 = hi6Var;
                if (unsafe2.compareAndSwapObject(hi6Var4, b, hi6Var3, hi6Var2)) {
                    if (hi6Var2.i()) {
                        hi6Var4.d();
                        return;
                    }
                    return;
                } else {
                    hi6Var = hi6Var4;
                    if (unsafe2.getObjectVolatile(hi6Var4, j) != hi6Var3) {
                        break;
                    } else {
                        this = hi6Var2;
                    }
                }
            }
            this = hi6Var2;
        }
    }

    public final Object f() {
        return rx.a.getObjectVolatile(this, a);
    }

    public final hi6 g() {
        Object f = f();
        ug9 ug9Var = f instanceof ug9 ? (ug9) f : null;
        if (ug9Var != null) {
            return ug9Var.a;
        }
        f.getClass();
        return (hi6) f;
    }

    public final hi6 h() {
        hi6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = rx.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            hi6 hi6Var = (hi6) objectVolatile;
            if (!hi6Var.i()) {
                return hi6Var;
            }
            objectVolatile = rx.a.getObjectVolatile(hi6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof ug9;
    }

    public String toString() {
        return new gi6(this, kb3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + kb3.a(this);
    }
}
