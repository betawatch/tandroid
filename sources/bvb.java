// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class bvb {
    public static final /* synthetic */ long b = ex.a.objectFieldOffset(bvb.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public n54[] a;

    public final void a(n54 n54Var) {
        n54Var.d((o54) this);
        n54[] n54VarArr = this.a;
        if (n54VarArr == null) {
            n54VarArr = new n54[4];
            this.a = n54VarArr;
        } else if (b() >= n54VarArr.length) {
            n54VarArr = (n54[]) Arrays.copyOf(n54VarArr, b() << 1);
            this.a = n54VarArr;
        }
        int b2 = b();
        ex.a.putIntVolatile(this, b, b2 + 1);
        n54VarArr[b2] = n54Var;
        n54Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ex.a.getIntVolatile(this, b);
    }

    public final void c(n54 n54Var) {
        synchronized (this) {
            if (n54Var.b() != null) {
                d(n54Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final n54 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        ex.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                n54 n54Var = objArr[i];
                n54Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (n54Var.compareTo(obj) < 0) {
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
        n54 n54Var2 = objArr[b()];
        n54Var2.getClass();
        n54Var2.d(null);
        n54Var2.b = -1;
        objArr[b()] = null;
        return n54Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            n54[] n54VarArr = this.a;
            n54VarArr.getClass();
            int i2 = (i - 1) / 2;
            n54 n54Var = n54VarArr[i2];
            n54Var.getClass();
            n54 n54Var2 = n54VarArr[i];
            n54Var2.getClass();
            if (n54Var.compareTo(n54Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        n54[] n54VarArr = this.a;
        n54VarArr.getClass();
        n54 n54Var = n54VarArr[i2];
        n54Var.getClass();
        n54 n54Var2 = n54VarArr[i];
        n54Var2.getClass();
        n54VarArr[i] = n54Var;
        n54VarArr[i2] = n54Var2;
        n54Var.b = i;
        n54Var2.b = i2;
    }
}
