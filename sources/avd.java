// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class avd {
    public static final /* synthetic */ long b = cz.a.objectFieldOffset(avd.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public xb4[] a;

    public final void a(xb4 xb4Var) {
        xb4Var.d((yb4) this);
        xb4[] xb4VarArr = this.a;
        if (xb4VarArr == null) {
            xb4VarArr = new xb4[4];
            this.a = xb4VarArr;
        } else if (b() >= xb4VarArr.length) {
            xb4VarArr = (xb4[]) Arrays.copyOf(xb4VarArr, b() << 1);
            this.a = xb4VarArr;
        }
        int b2 = b();
        cz.a.putIntVolatile(this, b, b2 + 1);
        xb4VarArr[b2] = xb4Var;
        xb4Var.b = b2;
        e(b2);
    }

    public final int b() {
        return cz.a.getIntVolatile(this, b);
    }

    public final void c(xb4 xb4Var) {
        synchronized (this) {
            if (xb4Var.b() != null) {
                d(xb4Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xb4 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        cz.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                xb4 xb4Var = objArr[i];
                xb4Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (xb4Var.compareTo(obj) < 0) {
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
        xb4 xb4Var2 = objArr[b()];
        xb4Var2.getClass();
        xb4Var2.d(null);
        xb4Var2.b = -1;
        objArr[b()] = null;
        return xb4Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            xb4[] xb4VarArr = this.a;
            xb4VarArr.getClass();
            int i2 = (i - 1) / 2;
            xb4 xb4Var = xb4VarArr[i2];
            xb4Var.getClass();
            xb4 xb4Var2 = xb4VarArr[i];
            xb4Var2.getClass();
            if (xb4Var.compareTo(xb4Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        xb4[] xb4VarArr = this.a;
        xb4VarArr.getClass();
        xb4 xb4Var = xb4VarArr[i2];
        xb4Var.getClass();
        xb4 xb4Var2 = xb4VarArr[i];
        xb4Var2.getClass();
        xb4VarArr[i] = xb4Var;
        xb4VarArr[i2] = xb4Var2;
        xb4Var.b = i;
        xb4Var2.b = i2;
    }
}
