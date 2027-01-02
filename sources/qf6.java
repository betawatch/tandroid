// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class qf6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = iy.a;
        a = unsafe.objectFieldOffset(qf6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(qf6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(qf6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(qf6 qf6Var, int i) {
        qf6 qf6Var2;
        qf6 qf6Var3;
        while (true) {
            qf6 h = this.h();
            if (h instanceof o86) {
                return (((o86) h).d & i) == 0 && h.c(qf6Var, i);
            }
            Unsafe unsafe = iy.a;
            unsafe.putObjectVolatile(qf6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(qf6Var, j, this);
            while (true) {
                Unsafe unsafe2 = iy.a;
                qf6Var2 = this;
                qf6Var3 = qf6Var;
                if (unsafe2.compareAndSwapObject(h, a, qf6Var2, qf6Var3)) {
                    qf6Var3.e(qf6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != qf6Var2) {
                    break;
                }
                this = qf6Var2;
                qf6Var = qf6Var3;
            }
            this = qf6Var2;
            qf6Var = qf6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qf6 d() {
        qf6 qf6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = iy.a;
            long j = b;
            qf6 qf6Var2 = (qf6) unsafe2.getObjectVolatile(this, j);
            qf6 qf6Var3 = null;
            qf6 qf6Var4 = qf6Var2;
            while (qf6Var4 != null) {
                Unsafe unsafe3 = iy.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(qf6Var4, j2);
                if (objectVolatile != this) {
                    qf6 qf6Var5 = qf6Var2;
                    qf6Var = this;
                    if (qf6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof za9)) {
                        objectVolatile.getClass();
                        qf6Var3 = qf6Var4;
                        qf6Var4 = (qf6) objectVolatile;
                    } else if (qf6Var3 != null) {
                        qf6 qf6Var6 = ((za9) objectVolatile).a;
                        do {
                            qf6 qf6Var7 = qf6Var4;
                            unsafe = iy.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(qf6Var3, a, qf6Var7, qf6Var6);
                            qf6Var4 = qf6Var7;
                            if (compareAndSwapObject) {
                                this = qf6Var;
                                qf6Var4 = qf6Var3;
                                qf6Var2 = qf6Var5;
                                qf6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(qf6Var3, j2) == qf6Var4);
                    } else {
                        if (qf6Var4 == null) {
                            o7f.e();
                            return null;
                        }
                        qf6Var4 = (qf6) unsafe3.getObjectVolatile(qf6Var4, j);
                    }
                    this = qf6Var;
                    qf6Var2 = qf6Var5;
                } else {
                    if (qf6Var2 == qf6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = iy.a;
                        qf6 qf6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(qf6Var8, b, qf6Var2, qf6Var4);
                        qf6 qf6Var9 = qf6Var2;
                        qf6Var = qf6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(qf6Var, j) == qf6Var9) {
                            this = qf6Var;
                            qf6Var2 = qf6Var9;
                        }
                    }
                }
                this = qf6Var;
            }
            o7f.e();
            return null;
        }
    }

    public final void e(qf6 qf6Var) {
        qf6 qf6Var2;
        while (true) {
            Unsafe unsafe = iy.a;
            long j = b;
            qf6 qf6Var3 = (qf6) unsafe.getObjectVolatile(qf6Var, j);
            if (this.f() != qf6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = iy.a;
                qf6Var2 = this;
                qf6 qf6Var4 = qf6Var;
                if (unsafe2.compareAndSwapObject(qf6Var4, b, qf6Var3, qf6Var2)) {
                    if (qf6Var2.i()) {
                        qf6Var4.d();
                        return;
                    }
                    return;
                } else {
                    qf6Var = qf6Var4;
                    if (unsafe2.getObjectVolatile(qf6Var4, j) != qf6Var3) {
                        break;
                    } else {
                        this = qf6Var2;
                    }
                }
            }
            this = qf6Var2;
        }
    }

    public final Object f() {
        return iy.a.getObjectVolatile(this, a);
    }

    public final qf6 g() {
        Object f = f();
        za9 za9Var = f instanceof za9 ? (za9) f : null;
        if (za9Var != null) {
            return za9Var.a;
        }
        f.getClass();
        return (qf6) f;
    }

    public final qf6 h() {
        qf6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = iy.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            qf6 qf6Var = (qf6) objectVolatile;
            if (!qf6Var.i()) {
                return qf6Var;
            }
            objectVolatile = iy.a.getObjectVolatile(qf6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof za9;
    }

    public String toString() {
        return new pf6(this, s83.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + s83.a(this);
    }
}
