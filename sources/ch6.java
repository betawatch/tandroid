// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ch6 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ long c;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = dx.a;
        a = unsafe.objectFieldOffset(ch6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(ch6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(ch6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(ch6 ch6Var, int i) {
        ch6 ch6Var2;
        ch6 ch6Var3;
        while (true) {
            ch6 h = this.h();
            if (h instanceof ka6) {
                return (((ka6) h).d & i) == 0 && h.c(ch6Var, i);
            }
            Unsafe unsafe = dx.a;
            unsafe.putObjectVolatile(ch6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(ch6Var, j, this);
            while (true) {
                Unsafe unsafe2 = dx.a;
                ch6Var2 = this;
                ch6Var3 = ch6Var;
                if (unsafe2.compareAndSwapObject(h, a, ch6Var2, ch6Var3)) {
                    ch6Var3.e(ch6Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(h, j) != ch6Var2) {
                    break;
                }
                this = ch6Var2;
                ch6Var = ch6Var3;
            }
            this = ch6Var2;
            ch6Var = ch6Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0029, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ch6 d() {
        ch6 ch6Var;
        Unsafe unsafe;
        loop0: while (true) {
            Unsafe unsafe2 = dx.a;
            long j = b;
            ch6 ch6Var2 = (ch6) unsafe2.getObjectVolatile(this, j);
            ch6 ch6Var3 = null;
            ch6 ch6Var4 = ch6Var2;
            while (ch6Var4 != null) {
                Unsafe unsafe3 = dx.a;
                long j2 = a;
                Object objectVolatile = unsafe3.getObjectVolatile(ch6Var4, j2);
                if (objectVolatile != this) {
                    ch6 ch6Var5 = ch6Var2;
                    ch6Var = this;
                    if (ch6Var.i()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof ye9)) {
                        objectVolatile.getClass();
                        ch6Var3 = ch6Var4;
                        ch6Var4 = (ch6) objectVolatile;
                    } else if (ch6Var3 != null) {
                        ch6 ch6Var6 = ((ye9) objectVolatile).a;
                        do {
                            ch6 ch6Var7 = ch6Var4;
                            unsafe = dx.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(ch6Var3, a, ch6Var7, ch6Var6);
                            ch6Var4 = ch6Var7;
                            if (compareAndSwapObject) {
                                this = ch6Var;
                                ch6Var4 = ch6Var3;
                                ch6Var2 = ch6Var5;
                                ch6Var3 = null;
                            }
                        } while (unsafe.getObjectVolatile(ch6Var3, j2) == ch6Var4);
                    } else {
                        if (ch6Var4 == null) {
                            kic.d();
                            return null;
                        }
                        ch6Var4 = (ch6) unsafe3.getObjectVolatile(ch6Var4, j);
                    }
                    this = ch6Var;
                    ch6Var2 = ch6Var5;
                } else {
                    if (ch6Var2 == ch6Var4) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = dx.a;
                        ch6 ch6Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(ch6Var8, b, ch6Var2, ch6Var4);
                        ch6 ch6Var9 = ch6Var2;
                        ch6Var = ch6Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(ch6Var, j) == ch6Var9) {
                            this = ch6Var;
                            ch6Var2 = ch6Var9;
                        }
                    }
                }
                this = ch6Var;
            }
            kic.d();
            return null;
        }
    }

    public final void e(ch6 ch6Var) {
        ch6 ch6Var2;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = b;
            ch6 ch6Var3 = (ch6) unsafe.getObjectVolatile(ch6Var, j);
            if (this.f() != ch6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = dx.a;
                ch6Var2 = this;
                ch6 ch6Var4 = ch6Var;
                if (unsafe2.compareAndSwapObject(ch6Var4, b, ch6Var3, ch6Var2)) {
                    if (ch6Var2.i()) {
                        ch6Var4.d();
                        return;
                    }
                    return;
                } else {
                    ch6Var = ch6Var4;
                    if (unsafe2.getObjectVolatile(ch6Var4, j) != ch6Var3) {
                        break;
                    } else {
                        this = ch6Var2;
                    }
                }
            }
            this = ch6Var2;
        }
    }

    public final Object f() {
        return dx.a.getObjectVolatile(this, a);
    }

    public final ch6 g() {
        Object f = f();
        ye9 ye9Var = f instanceof ye9 ? (ye9) f : null;
        if (ye9Var != null) {
            return ye9Var.a;
        }
        f.getClass();
        return (ch6) f;
    }

    public final ch6 h() {
        ch6 d = d();
        if (d != null) {
            return d;
        }
        Unsafe unsafe = dx.a;
        long j = b;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            ch6 ch6Var = (ch6) objectVolatile;
            if (!ch6Var.i()) {
                return ch6Var;
            }
            objectVolatile = dx.a.getObjectVolatile(ch6Var, j);
        }
    }

    public boolean i() {
        return f() instanceof ye9;
    }

    public String toString() {
        return new bh6(this, ra3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + ra3.a(this);
    }
}
