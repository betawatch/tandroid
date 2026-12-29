// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class ml6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = ny.a;
        a = unsafe.objectFieldOffset(ml6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(ml6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(ml6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(ml6 ml6Var, int i) {
        ml6 ml6Var2;
        ml6 ml6Var3;
        while (true) {
            ml6 h = this.h();
            if (h instanceof fe6) {
                return (((fe6) h).d & i) == 0 && h.c(ml6Var, i);
            }
            Unsafe unsafe = ny.a;
            unsafe.putObjectVolatile(ml6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(ml6Var, j, this);
            while (true) {
                Unsafe unsafe2 = ny.a;
                ml6Var2 = this;
                ml6Var3 = ml6Var;
                if (unsafe2.compareAndSwapObject(h, a, ml6Var2, ml6Var3)) {
                    ml6Var3.e(ml6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != ml6Var2) {
                    break;
                }
                this = ml6Var2;
                ml6Var = ml6Var3;
            }
            this = ml6Var2;
            ml6Var = ml6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ml6 d() {
        ml6 ml6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = ny.a;
            long j = b;
            ml6 ml6Var2 = (ml6) unsafe2.getObjectVolatile(this, j);
            ml6 ml6Var3 = null;
            ml6 ml6Var4 = ml6Var2;
            while (ml6Var4 != null) {
                Unsafe unsafe3 = ny.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(ml6Var4, j2);
                if (objectVolatile != this) {
                    ml6 ml6Var5 = ml6Var2;
                    ml6Var = this;
                    if (ml6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof ck9)) {
                        objectVolatile.getClass();
                        ml6Var3 = ml6Var4;
                        ml6Var4 = (ml6) objectVolatile;
                    } else if (ml6Var3 != null) {
                        ml6 ml6Var6 = ((ck9) objectVolatile).a;
                        do {
                            ml6 ml6Var7 = ml6Var4;
                            unsafe = ny.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(ml6Var3, a, ml6Var7, ml6Var6);
                            ml6Var4 = ml6Var7;
                            if (compareAndSwapObject) {
                                this = ml6Var;
                                ml6Var4 = ml6Var3;
                                ml6Var2 = ml6Var5;
                                ml6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(ml6Var3, j2) == ml6Var4);
                    } else {
                        if (ml6Var4 == null) {
                            cze.e();
                            return null;
                        }
                        ml6Var4 = (ml6) unsafe3.getObjectVolatile(ml6Var4, j);
                    }
                    this = ml6Var;
                    ml6Var2 = ml6Var5;
                } else {
                    if (ml6Var2 == ml6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = ny.a;
                        ml6 ml6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(ml6Var8, b, ml6Var2, ml6Var4);
                        ml6 ml6Var9 = ml6Var2;
                        ml6Var = ml6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(ml6Var, j) == ml6Var9) {
                            this = ml6Var;
                            ml6Var2 = ml6Var9;
                        }
                    }
                }
                this = ml6Var;
            }
            cze.e();
            return null;
        }
    }

    public final void e(ml6 ml6Var) {
        ml6 ml6Var2;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = b;
            ml6 ml6Var3 = (ml6) unsafe.getObjectVolatile(ml6Var, j);
            if (this.f() != ml6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ny.a;
                ml6Var2 = this;
                ml6 ml6Var4 = ml6Var;
                if (unsafe2.compareAndSwapObject(ml6Var4, b, ml6Var3, ml6Var2)) {
                    if (ml6Var2.i()) {
                        ml6Var4.d();
                        return;
                    }
                    return;
                } else {
                    ml6Var = ml6Var4;
                    if (unsafe2.getObjectVolatile(ml6Var4, j) != ml6Var3) {
                        break;
                    } else {
                        this = ml6Var2;
                    }
                }
            }
            this = ml6Var2;
        }
    }

    public final Object f() {
        return ny.a.getObjectVolatile(this, a);
    }

    public final ml6 g() {
        Object f = f();
        ck9 ck9Var = f instanceof ck9 ? (ck9) f : null;
        if (ck9Var != null) {
            return ck9Var.a;
        }
        f.getClass();
        return (ml6) f;
    }

    public final ml6 h() {
        ml6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = ny.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            ml6 ml6Var = (ml6) objectVolatile;
            if (!ml6Var.i()) {
                return ml6Var;
            }
            objectVolatile = ny.a.getObjectVolatile(ml6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof ck9;
    }

    public String toString() {
        return new ll6(this, mb3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + mb3.a(this);
    }
}
