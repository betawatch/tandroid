// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class nzb {
    public static final /* synthetic */ long b = ay.a.objectFieldOffset(nzb.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public k74[] a;

    public final void a(k74 k74Var) {
        k74Var.d((l74) this);
        k74[] k74VarArr = this.a;
        if (k74VarArr == null) {
            k74VarArr = new k74[4];
            this.a = k74VarArr;
        } else if (b() >= k74VarArr.length) {
            k74VarArr = (k74[]) Arrays.copyOf(k74VarArr, b() << 1);
            this.a = k74VarArr;
        }
        int b2 = b();
        ay.a.putIntVolatile(this, b, b2 + 1);
        k74VarArr[b2] = k74Var;
        k74Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ay.a.getIntVolatile(this, b);
    }

    public final void c(k74 k74Var) {
        synchronized (this) {
            if (k74Var.b() != null) {
                d(k74Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k74 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        ay.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                k74 k74Var = objArr[i];
                k74Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (k74Var.compareTo(obj) < 0) {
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
        k74 k74Var2 = objArr[b()];
        k74Var2.getClass();
        k74Var2.d(null);
        k74Var2.b = -1;
        objArr[b()] = null;
        return k74Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            k74[] k74VarArr = this.a;
            k74VarArr.getClass();
            int i2 = (i - 1) / 2;
            k74 k74Var = k74VarArr[i2];
            k74Var.getClass();
            k74 k74Var2 = k74VarArr[i];
            k74Var2.getClass();
            if (k74Var.compareTo(k74Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        k74[] k74VarArr = this.a;
        k74VarArr.getClass();
        k74 k74Var = k74VarArr[i2];
        k74Var.getClass();
        k74 k74Var2 = k74VarArr[i];
        k74Var2.getClass();
        k74VarArr[i] = k74Var;
        k74VarArr[i2] = k74Var2;
        k74Var.b = i;
        k74Var2.b = i2;
    }
}
