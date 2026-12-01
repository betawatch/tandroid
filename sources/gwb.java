// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class gwb {
    public static final /* synthetic */ long b = dx.a.objectFieldOffset(gwb.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public j64[] a;

    public final void a(j64 j64Var) {
        j64Var.d((k64) this);
        j64[] j64VarArr = this.a;
        if (j64VarArr == null) {
            j64VarArr = new j64[4];
            this.a = j64VarArr;
        } else if (b() >= j64VarArr.length) {
            j64VarArr = (j64[]) Arrays.copyOf(j64VarArr, b() << 1);
            this.a = j64VarArr;
        }
        int b2 = b();
        dx.a.putIntVolatile(this, b, b2 + 1);
        j64VarArr[b2] = j64Var;
        j64Var.b = b2;
        e(b2);
    }

    public final int b() {
        return dx.a.getIntVolatile(this, b);
    }

    public final void c(j64 j64Var) {
        synchronized (this) {
            if (j64Var.b() != null) {
                d(j64Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j64 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        dx.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                j64 j64Var = objArr[i];
                j64Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (j64Var.compareTo(obj) < 0) {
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
        j64 j64Var2 = objArr[b()];
        j64Var2.getClass();
        j64Var2.d(null);
        j64Var2.b = -1;
        objArr[b()] = null;
        return j64Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            j64[] j64VarArr = this.a;
            j64VarArr.getClass();
            int i2 = (i - 1) / 2;
            j64 j64Var = j64VarArr[i2];
            j64Var.getClass();
            j64 j64Var2 = j64VarArr[i];
            j64Var2.getClass();
            if (j64Var.compareTo(j64Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        j64[] j64VarArr = this.a;
        j64VarArr.getClass();
        j64 j64Var = j64VarArr[i2];
        j64Var.getClass();
        j64 j64Var2 = j64VarArr[i];
        j64Var2.getClass();
        j64VarArr[i] = j64Var;
        j64VarArr[i2] = j64Var2;
        j64Var.b = i;
        j64Var2.b = i2;
    }
}
