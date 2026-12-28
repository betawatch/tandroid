// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class fme {
    public static final /* synthetic */ long b = ny.a.objectFieldOffset(fme.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public i84[] a;

    public final void a(i84 i84Var) {
        i84Var.d((j84) this);
        i84[] i84VarArr = this.a;
        if (i84VarArr == null) {
            i84VarArr = new i84[4];
            this.a = i84VarArr;
        } else if (b() >= i84VarArr.length) {
            i84VarArr = (i84[]) Arrays.copyOf(i84VarArr, b() << 1);
            this.a = i84VarArr;
        }
        int b2 = b();
        ny.a.putIntVolatile(this, b, b2 + 1);
        i84VarArr[b2] = i84Var;
        i84Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ny.a.getIntVolatile(this, b);
    }

    public final void c(i84 i84Var) {
        synchronized (this) {
            if (i84Var.b() != null) {
                d(i84Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final i84 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        ny.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                i84 i84Var = objArr[i];
                i84Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (i84Var.compareTo(obj) < 0) {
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
        i84 i84Var2 = objArr[b()];
        i84Var2.getClass();
        i84Var2.d(null);
        i84Var2.b = -1;
        objArr[b()] = null;
        return i84Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            i84[] i84VarArr = this.a;
            i84VarArr.getClass();
            int i2 = (i - 1) / 2;
            i84 i84Var = i84VarArr[i2];
            i84Var.getClass();
            i84 i84Var2 = i84VarArr[i];
            i84Var2.getClass();
            if (i84Var.compareTo(i84Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        i84[] i84VarArr = this.a;
        i84VarArr.getClass();
        i84 i84Var = i84VarArr[i2];
        i84Var.getClass();
        i84 i84Var2 = i84VarArr[i];
        i84Var2.getClass();
        i84VarArr[i] = i84Var;
        i84VarArr[i2] = i84Var2;
        i84Var.b = i;
        i84Var2.b = i2;
    }
}
