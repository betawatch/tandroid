// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class qtd {
    public static final /* synthetic */ long b = cz.a.objectFieldOffset(qtd.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public wb4[] a;

    public final void a(wb4 wb4Var) {
        wb4Var.d((xb4) this);
        wb4[] wb4VarArr = this.a;
        if (wb4VarArr == null) {
            wb4VarArr = new wb4[4];
            this.a = wb4VarArr;
        } else if (b() >= wb4VarArr.length) {
            wb4VarArr = (wb4[]) Arrays.copyOf(wb4VarArr, b() << 1);
            this.a = wb4VarArr;
        }
        int b2 = b();
        cz.a.putIntVolatile(this, b, b2 + 1);
        wb4VarArr[b2] = wb4Var;
        wb4Var.b = b2;
        e(b2);
    }

    public final int b() {
        return cz.a.getIntVolatile(this, b);
    }

    public final void c(wb4 wb4Var) {
        synchronized (this) {
            if (wb4Var.b() != null) {
                d(wb4Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wb4 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        cz.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                wb4 wb4Var = objArr[i];
                wb4Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (wb4Var.compareTo(obj) < 0) {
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
        wb4 wb4Var2 = objArr[b()];
        wb4Var2.getClass();
        wb4Var2.d(null);
        wb4Var2.b = -1;
        objArr[b()] = null;
        return wb4Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            wb4[] wb4VarArr = this.a;
            wb4VarArr.getClass();
            int i2 = (i - 1) / 2;
            wb4 wb4Var = wb4VarArr[i2];
            wb4Var.getClass();
            wb4 wb4Var2 = wb4VarArr[i];
            wb4Var2.getClass();
            if (wb4Var.compareTo(wb4Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        wb4[] wb4VarArr = this.a;
        wb4VarArr.getClass();
        wb4 wb4Var = wb4VarArr[i2];
        wb4Var.getClass();
        wb4 wb4Var2 = wb4VarArr[i];
        wb4Var2.getClass();
        wb4VarArr[i] = wb4Var;
        wb4VarArr[i2] = wb4Var2;
        wb4Var.b = i;
        wb4Var2.b = i2;
    }
}
