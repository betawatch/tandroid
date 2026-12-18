// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class u9c {
    public static final /* synthetic */ long b = ey.a.objectFieldOffset(u9c.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public xa4[] a;

    public final void a(xa4 xa4Var) {
        xa4Var.d((ya4) this);
        xa4[] xa4VarArr = this.a;
        if (xa4VarArr == null) {
            xa4VarArr = new xa4[4];
            this.a = xa4VarArr;
        } else if (b() >= xa4VarArr.length) {
            xa4VarArr = (xa4[]) Arrays.copyOf(xa4VarArr, b() << 1);
            this.a = xa4VarArr;
        }
        int b2 = b();
        ey.a.putIntVolatile(this, b, b2 + 1);
        xa4VarArr[b2] = xa4Var;
        xa4Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ey.a.getIntVolatile(this, b);
    }

    public final void c(xa4 xa4Var) {
        synchronized (this) {
            if (xa4Var.b() != null) {
                d(xa4Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xa4 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        ey.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                xa4 xa4Var = objArr[i];
                xa4Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (xa4Var.compareTo(obj) < 0) {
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
        xa4 xa4Var2 = objArr[b()];
        xa4Var2.getClass();
        xa4Var2.d(null);
        xa4Var2.b = -1;
        objArr[b()] = null;
        return xa4Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            xa4[] xa4VarArr = this.a;
            xa4VarArr.getClass();
            int i2 = (i - 1) / 2;
            xa4 xa4Var = xa4VarArr[i2];
            xa4Var.getClass();
            xa4 xa4Var2 = xa4VarArr[i];
            xa4Var2.getClass();
            if (xa4Var.compareTo(xa4Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        xa4[] xa4VarArr = this.a;
        xa4VarArr.getClass();
        xa4 xa4Var = xa4VarArr[i2];
        xa4Var.getClass();
        xa4 xa4Var2 = xa4VarArr[i];
        xa4Var2.getClass();
        xa4VarArr[i] = xa4Var;
        xa4VarArr[i2] = xa4Var2;
        xa4Var.b = i;
        xa4Var2.b = i2;
    }
}
