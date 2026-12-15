// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class l1c {
    public static final /* synthetic */ long b = cy.a.objectFieldOffset(l1c.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public a84[] a;

    public final void a(a84 a84Var) {
        a84Var.d((b84) this);
        a84[] a84VarArr = this.a;
        if (a84VarArr == null) {
            a84VarArr = new a84[4];
            this.a = a84VarArr;
        } else if (b() >= a84VarArr.length) {
            a84VarArr = (a84[]) Arrays.copyOf(a84VarArr, b() << 1);
            this.a = a84VarArr;
        }
        int b2 = b();
        cy.a.putIntVolatile(this, b, b2 + 1);
        a84VarArr[b2] = a84Var;
        a84Var.b = b2;
        e(b2);
    }

    public final int b() {
        return cy.a.getIntVolatile(this, b);
    }

    public final void c(a84 a84Var) {
        synchronized (this) {
            if (a84Var.b() != null) {
                d(a84Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a84 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        cy.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                a84 a84Var = objArr[i];
                a84Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (a84Var.compareTo(obj) < 0) {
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
        a84 a84Var2 = objArr[b()];
        a84Var2.getClass();
        a84Var2.d(null);
        a84Var2.b = -1;
        objArr[b()] = null;
        return a84Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            a84[] a84VarArr = this.a;
            a84VarArr.getClass();
            int i2 = (i - 1) / 2;
            a84 a84Var = a84VarArr[i2];
            a84Var.getClass();
            a84 a84Var2 = a84VarArr[i];
            a84Var2.getClass();
            if (a84Var.compareTo(a84Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        a84[] a84VarArr = this.a;
        a84VarArr.getClass();
        a84 a84Var = a84VarArr[i2];
        a84Var.getClass();
        a84 a84Var2 = a84VarArr[i];
        a84Var2.getClass();
        a84VarArr[i] = a84Var;
        a84VarArr[i2] = a84Var2;
        a84Var.b = i;
        a84Var2.b = i2;
    }
}
