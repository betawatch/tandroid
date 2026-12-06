// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class mi6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = wx.a;
        a = unsafe.objectFieldOffset(mi6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(mi6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(mi6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(mi6 mi6Var, int i) {
        mi6 mi6Var2;
        mi6 mi6Var3;
        while (true) {
            mi6 h = this.h();
            if (h instanceof ub6) {
                return (((ub6) h).d & i) == 0 && h.c(mi6Var, i);
            }
            Unsafe unsafe = wx.a;
            unsafe.putObjectVolatile(mi6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(mi6Var, j, this);
            while (true) {
                Unsafe unsafe2 = wx.a;
                mi6Var2 = this;
                mi6Var3 = mi6Var;
                if (unsafe2.compareAndSwapObject(h, a, mi6Var2, mi6Var3)) {
                    mi6Var3.e(mi6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != mi6Var2) {
                    break;
                }
                this = mi6Var2;
                mi6Var = mi6Var3;
            }
            this = mi6Var2;
            mi6Var = mi6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mi6 d() {
        mi6 mi6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = wx.a;
            long j = b;
            mi6 mi6Var2 = (mi6) unsafe2.getObjectVolatile(this, j);
            mi6 mi6Var3 = null;
            mi6 mi6Var4 = mi6Var2;
            while (mi6Var4 != null) {
                Unsafe unsafe3 = wx.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(mi6Var4, j2);
                if (objectVolatile != this) {
                    mi6 mi6Var5 = mi6Var2;
                    mi6Var = this;
                    if (mi6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof fh9)) {
                        objectVolatile.getClass();
                        mi6Var3 = mi6Var4;
                        mi6Var4 = (mi6) objectVolatile;
                    } else if (mi6Var3 != null) {
                        mi6 mi6Var6 = ((fh9) objectVolatile).a;
                        do {
                            mi6 mi6Var7 = mi6Var4;
                            unsafe = wx.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(mi6Var3, a, mi6Var7, mi6Var6);
                            mi6Var4 = mi6Var7;
                            if (compareAndSwapObject) {
                                this = mi6Var;
                                mi6Var4 = mi6Var3;
                                mi6Var2 = mi6Var5;
                                mi6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(mi6Var3, j2) == mi6Var4);
                    } else {
                        if (mi6Var4 == null) {
                            lec.d();
                            return null;
                        }
                        mi6Var4 = (mi6) unsafe3.getObjectVolatile(mi6Var4, j);
                    }
                    this = mi6Var;
                    mi6Var2 = mi6Var5;
                } else {
                    if (mi6Var2 == mi6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = wx.a;
                        mi6 mi6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(mi6Var8, b, mi6Var2, mi6Var4);
                        mi6 mi6Var9 = mi6Var2;
                        mi6Var = mi6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(mi6Var, j) == mi6Var9) {
                            this = mi6Var;
                            mi6Var2 = mi6Var9;
                        }
                    }
                }
                this = mi6Var;
            }
            lec.d();
            return null;
        }
    }

    public final void e(mi6 mi6Var) {
        mi6 mi6Var2;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = b;
            mi6 mi6Var3 = (mi6) unsafe.getObjectVolatile(mi6Var, j);
            if (this.f() != mi6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = wx.a;
                mi6Var2 = this;
                mi6 mi6Var4 = mi6Var;
                if (unsafe2.compareAndSwapObject(mi6Var4, b, mi6Var3, mi6Var2)) {
                    if (mi6Var2.i()) {
                        mi6Var4.d();
                        return;
                    }
                    return;
                } else {
                    mi6Var = mi6Var4;
                    if (unsafe2.getObjectVolatile(mi6Var4, j) != mi6Var3) {
                        break;
                    } else {
                        this = mi6Var2;
                    }
                }
            }
            this = mi6Var2;
        }
    }

    public final Object f() {
        return wx.a.getObjectVolatile(this, a);
    }

    public final mi6 g() {
        Object f = f();
        fh9 fh9Var = f instanceof fh9 ? (fh9) f : null;
        if (fh9Var != null) {
            return fh9Var.a;
        }
        f.getClass();
        return (mi6) f;
    }

    public final mi6 h() {
        mi6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = wx.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            mi6 mi6Var = (mi6) objectVolatile;
            if (!mi6Var.i()) {
                return mi6Var;
            }
            objectVolatile = wx.a.getObjectVolatile(mi6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof fh9;
    }

    public String toString() {
        return new li6(this, pb3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + pb3.a(this);
    }
}
