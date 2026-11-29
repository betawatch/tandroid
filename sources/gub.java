// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class gub {
    public static final /* synthetic */ long b = fy.a.objectFieldOffset(gub.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public g64[] a;

    public final void a(g64 g64Var) {
        g64Var.d((h64) this);
        g64[] g64VarArr = this.a;
        if (g64VarArr == null) {
            g64VarArr = new g64[4];
            this.a = g64VarArr;
        } else if (b() >= g64VarArr.length) {
            g64VarArr = (g64[]) Arrays.copyOf(g64VarArr, b() << 1);
            this.a = g64VarArr;
        }
        int b2 = b();
        fy.a.putIntVolatile(this, b, b2 + 1);
        g64VarArr[b2] = g64Var;
        g64Var.b = b2;
        e(b2);
    }

    public final int b() {
        return fy.a.getIntVolatile(this, b);
    }

    public final void c(g64 g64Var) {
        synchronized (this) {
            if (g64Var.b() != null) {
                d(g64Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final g64 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        fy.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                g64 g64Var = objArr[i];
                g64Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (g64Var.compareTo(obj) < 0) {
                    f(i, i2);
                    e(i2);
                }
            }
            while (true) {
                int i3 = i << 1;
                int i4 = i3 + 1;
                if (i4 >= b()) {
                    break;
                }
                Object[] objArr2 = this.a;
                objArr2.getClass();
                int i5 = i3 + 2;
                if (i5 < b()) {
                    Comparable comparable = objArr2[i5];
                    comparable.getClass();
                    Object obj2 = objArr2[i4];
                    obj2.getClass();
                }
                i5 = i4;
                Comparable comparable2 = objArr2[i];
                comparable2.getClass();
                Comparable comparable3 = objArr2[i5];
                comparable3.getClass();
                if (comparable2.compareTo(comparable3) <= 0) {
                    break;
                }
                f(i, i5);
                i = i5;
            }
        }
        g64 g64Var2 = objArr[b()];
        g64Var2.getClass();
        g64Var2.d(null);
        g64Var2.b = -1;
        objArr[b()] = null;
        return g64Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            g64[] g64VarArr = this.a;
            g64VarArr.getClass();
            int i2 = (i - 1) / 2;
            g64 g64Var = g64VarArr[i2];
            g64Var.getClass();
            g64 g64Var2 = g64VarArr[i];
            g64Var2.getClass();
            if (g64Var.compareTo(g64Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        g64[] g64VarArr = this.a;
        g64VarArr.getClass();
        g64 g64Var = g64VarArr[i2];
        g64Var.getClass();
        g64 g64Var2 = g64VarArr[i];
        g64Var2.getClass();
        g64VarArr[i] = g64Var;
        g64VarArr[i2] = g64Var2;
        g64Var.b = i;
        g64Var2.b = i2;
    }
}
