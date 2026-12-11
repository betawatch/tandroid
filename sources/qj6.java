// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class qj6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = ay.a;
        a = unsafe.objectFieldOffset(qj6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(qj6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(qj6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(qj6 qj6Var, int i) {
        qj6 qj6Var2;
        qj6 qj6Var3;
        while (true) {
            qj6 h = this.h();
            if (h instanceof yc6) {
                return (((yc6) h).d & i) == 0 && h.c(qj6Var, i);
            }
            Unsafe unsafe = ay.a;
            unsafe.putObjectVolatile(qj6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(qj6Var, j, this);
            while (true) {
                Unsafe unsafe2 = ay.a;
                qj6Var2 = this;
                qj6Var3 = qj6Var;
                if (unsafe2.compareAndSwapObject(h, a, qj6Var2, qj6Var3)) {
                    qj6Var3.e(qj6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != qj6Var2) {
                    break;
                }
                this = qj6Var2;
                qj6Var = qj6Var3;
            }
            this = qj6Var2;
            qj6Var = qj6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qj6 d() {
        qj6 qj6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = ay.a;
            long j = b;
            qj6 qj6Var2 = (qj6) unsafe2.getObjectVolatile(this, j);
            qj6 qj6Var3 = null;
            qj6 qj6Var4 = qj6Var2;
            while (qj6Var4 != null) {
                Unsafe unsafe3 = ay.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(qj6Var4, j2);
                if (objectVolatile != this) {
                    qj6 qj6Var5 = qj6Var2;
                    qj6Var = this;
                    if (qj6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof zh9)) {
                        objectVolatile.getClass();
                        qj6Var3 = qj6Var4;
                        qj6Var4 = (qj6) objectVolatile;
                    } else if (qj6Var3 != null) {
                        qj6 qj6Var6 = ((zh9) objectVolatile).a;
                        do {
                            qj6 qj6Var7 = qj6Var4;
                            unsafe = ay.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(qj6Var3, a, qj6Var7, qj6Var6);
                            qj6Var4 = qj6Var7;
                            if (compareAndSwapObject) {
                                this = qj6Var;
                                qj6Var4 = qj6Var3;
                                qj6Var2 = qj6Var5;
                                qj6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(qj6Var3, j2) == qj6Var4);
                    } else {
                        if (qj6Var4 == null) {
                            odc.d();
                            return null;
                        }
                        qj6Var4 = (qj6) unsafe3.getObjectVolatile(qj6Var4, j);
                    }
                    this = qj6Var;
                    qj6Var2 = qj6Var5;
                } else {
                    if (qj6Var2 == qj6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = ay.a;
                        qj6 qj6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(qj6Var8, b, qj6Var2, qj6Var4);
                        qj6 qj6Var9 = qj6Var2;
                        qj6Var = qj6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(qj6Var, j) == qj6Var9) {
                            this = qj6Var;
                            qj6Var2 = qj6Var9;
                        }
                    }
                }
                this = qj6Var;
            }
            odc.d();
            return null;
        }
    }

    public final void e(qj6 qj6Var) {
        qj6 qj6Var2;
        while (true) {
            Unsafe unsafe = ay.a;
            long j = b;
            qj6 qj6Var3 = (qj6) unsafe.getObjectVolatile(qj6Var, j);
            if (this.f() != qj6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ay.a;
                qj6Var2 = this;
                qj6 qj6Var4 = qj6Var;
                if (unsafe2.compareAndSwapObject(qj6Var4, b, qj6Var3, qj6Var2)) {
                    if (qj6Var2.i()) {
                        qj6Var4.d();
                        return;
                    }
                    return;
                } else {
                    qj6Var = qj6Var4;
                    if (unsafe2.getObjectVolatile(qj6Var4, j) != qj6Var3) {
                        break;
                    } else {
                        this = qj6Var2;
                    }
                }
            }
            this = qj6Var2;
        }
    }

    public final Object f() {
        return ay.a.getObjectVolatile(this, a);
    }

    public final qj6 g() {
        Object f = f();
        zh9 zh9Var = f instanceof zh9 ? (zh9) f : null;
        if (zh9Var != null) {
            return zh9Var.a;
        }
        f.getClass();
        return (qj6) f;
    }

    public final qj6 h() {
        qj6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = ay.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            qj6 qj6Var = (qj6) objectVolatile;
            if (!qj6Var.i()) {
                return qj6Var;
            }
            objectVolatile = ay.a.getObjectVolatile(qj6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof zh9;
    }

    public String toString() {
        return new pj6(this, sb3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + sb3.a(this);
    }
}
