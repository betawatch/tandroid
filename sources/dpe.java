// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class dpe {
    public static final /* synthetic */ long b = ny.a.objectFieldOffset(dpe.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public j84[] a;

    public final void a(j84 j84Var) {
        j84Var.d((k84) this);
        j84[] j84VarArr = this.a;
        if (j84VarArr == null) {
            j84VarArr = new j84[4];
            this.a = j84VarArr;
        } else if (b() >= j84VarArr.length) {
            j84VarArr = (j84[]) Arrays.copyOf(j84VarArr, b() << 1);
            this.a = j84VarArr;
        }
        int b2 = b();
        ny.a.putIntVolatile(this, b, b2 + 1);
        j84VarArr[b2] = j84Var;
        j84Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ny.a.getIntVolatile(this, b);
    }

    public final void c(j84 j84Var) {
        synchronized (this) {
            if (j84Var.b() != null) {
                d(j84Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j84 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        ny.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                j84 j84Var = objArr[i];
                j84Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (j84Var.compareTo(obj) < 0) {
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
        j84 j84Var2 = objArr[b()];
        j84Var2.getClass();
        j84Var2.d(null);
        j84Var2.b = -1;
        objArr[b()] = null;
        return j84Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            j84[] j84VarArr = this.a;
            j84VarArr.getClass();
            int i2 = (i - 1) / 2;
            j84 j84Var = j84VarArr[i2];
            j84Var.getClass();
            j84 j84Var2 = j84VarArr[i];
            j84Var2.getClass();
            if (j84Var.compareTo(j84Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        j84[] j84VarArr = this.a;
        j84VarArr.getClass();
        j84 j84Var = j84VarArr[i2];
        j84Var.getClass();
        j84 j84Var2 = j84VarArr[i];
        j84Var2.getClass();
        j84VarArr[i] = j84Var;
        j84VarArr[i2] = j84Var2;
        j84Var.b = i;
        j84Var2.b = i2;
    }
}
