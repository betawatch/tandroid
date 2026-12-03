// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class jt2 {
    public static final /* synthetic */ long a;
    public static final /* synthetic */ long b;
    public static final /* synthetic */ int c = 0;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = rx.a;
        a = unsafe.objectFieldOffset(jt2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(jt2.class.getDeclaredField("_prev$volatile"));
    }

    public jt2(s4a s4aVar) {
        this._prev$volatile = s4aVar;
    }

    public final void b() {
        rx.a.putObjectVolatile(this, b, (Object) null);
    }

    public final jt2 c() {
        Object objectVolatile = rx.a.getObjectVolatile(this, a);
        if (objectVolatile == uf3.a) {
            return null;
        }
        return (jt2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        jt2 jt2Var;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = rx.a;
            long j = b;
            jt2 jt2Var2 = (jt2) unsafe2.getObjectVolatile(this, j);
            while (jt2Var2 != null && jt2Var2.d()) {
                jt2Var2 = (jt2) rx.a.getObjectVolatile(jt2Var2, j);
            }
            jt2 c2 = c();
            c2.getClass();
            do {
                jt2Var = c2;
                if (!jt2Var.d()) {
                    break;
                } else {
                    c2 = jt2Var.c();
                }
            } while (c2 != null);
            while (true) {
                Object objectVolatile = rx.a.getObjectVolatile(jt2Var, j);
                jt2 jt2Var3 = ((jt2) objectVolatile) == null ? null : jt2Var2;
                do {
                    unsafe = rx.a;
                    if (unsafe.compareAndSwapObject(jt2Var, b, objectVolatile, jt2Var3)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(jt2Var, j) == objectVolatile);
            }
            if (jt2Var2 != null) {
                unsafe.putObjectVolatile(jt2Var2, a, jt2Var);
            }
            if (!jt2Var.d() || jt2Var.c() == null) {
                if (jt2Var2 == null || !jt2Var2.d()) {
                    return;
                }
            }
        }
    }
}
