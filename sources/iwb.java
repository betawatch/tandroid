// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class iwb {
    public static final /* synthetic */ long b = dx.a.objectFieldOffset(iwb.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public i64[] a;

    public final void a(i64 i64Var) {
        i64Var.d((j64) this);
        i64[] i64VarArr = this.a;
        if (i64VarArr == null) {
            i64VarArr = new i64[4];
            this.a = i64VarArr;
        } else if (b() >= i64VarArr.length) {
            i64VarArr = (i64[]) Arrays.copyOf(i64VarArr, b() << 1);
            this.a = i64VarArr;
        }
        int b2 = b();
        dx.a.putIntVolatile(this, b, b2 + 1);
        i64VarArr[b2] = i64Var;
        i64Var.b = b2;
        e(b2);
    }

    public final int b() {
        return dx.a.getIntVolatile(this, b);
    }

    public final void c(i64 i64Var) {
        synchronized (this) {
            if (i64Var.b() != null) {
                d(i64Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final i64 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        dx.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                i64 i64Var = objArr[i];
                i64Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (i64Var.compareTo(obj) < 0) {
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
        i64 i64Var2 = objArr[b()];
        i64Var2.getClass();
        i64Var2.d(null);
        i64Var2.b = -1;
        objArr[b()] = null;
        return i64Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            i64[] i64VarArr = this.a;
            i64VarArr.getClass();
            int i2 = (i - 1) / 2;
            i64 i64Var = i64VarArr[i2];
            i64Var.getClass();
            i64 i64Var2 = i64VarArr[i];
            i64Var2.getClass();
            if (i64Var.compareTo(i64Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        i64[] i64VarArr = this.a;
        i64VarArr.getClass();
        i64 i64Var = i64VarArr[i2];
        i64Var.getClass();
        i64 i64Var2 = i64VarArr[i];
        i64Var2.getClass();
        i64VarArr[i] = i64Var;
        i64VarArr[i2] = i64Var2;
        i64Var.b = i;
        i64Var2.b = i2;
    }
}
