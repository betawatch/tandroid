// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ttb {
    public static final /* synthetic */ long b = ex.a.objectFieldOffset(ttb.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public l54[] a;

    public final void a(l54 l54Var) {
        l54Var.d((m54) this);
        l54[] l54VarArr = this.a;
        if (l54VarArr == null) {
            l54VarArr = new l54[4];
            this.a = l54VarArr;
        } else if (b() >= l54VarArr.length) {
            l54VarArr = (l54[]) Arrays.copyOf(l54VarArr, b() << 1);
            this.a = l54VarArr;
        }
        int b2 = b();
        ex.a.putIntVolatile(this, b, b2 + 1);
        l54VarArr[b2] = l54Var;
        l54Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ex.a.getIntVolatile(this, b);
    }

    public final void c(l54 l54Var) {
        synchronized (this) {
            if (l54Var.b() != null) {
                d(l54Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final l54 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        ex.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                l54 l54Var = objArr[i];
                l54Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (l54Var.compareTo(obj) < 0) {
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
        l54 l54Var2 = objArr[b()];
        l54Var2.getClass();
        l54Var2.d(null);
        l54Var2.b = -1;
        objArr[b()] = null;
        return l54Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            l54[] l54VarArr = this.a;
            l54VarArr.getClass();
            int i2 = (i - 1) / 2;
            l54 l54Var = l54VarArr[i2];
            l54Var.getClass();
            l54 l54Var2 = l54VarArr[i];
            l54Var2.getClass();
            if (l54Var.compareTo(l54Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        l54[] l54VarArr = this.a;
        l54VarArr.getClass();
        l54 l54Var = l54VarArr[i2];
        l54Var.getClass();
        l54 l54Var2 = l54VarArr[i];
        l54Var2.getClass();
        l54VarArr[i] = l54Var;
        l54VarArr[i2] = l54Var2;
        l54Var.b = i;
        l54Var2.b = i2;
    }
}
