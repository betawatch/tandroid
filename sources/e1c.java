// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class e1c {
    public static final /* synthetic */ long b = cy.a.objectFieldOffset(e1c.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public y74[] a;

    public final void a(y74 y74Var) {
        y74Var.d((z74) this);
        y74[] y74VarArr = this.a;
        if (y74VarArr == null) {
            y74VarArr = new y74[4];
            this.a = y74VarArr;
        } else if (b() >= y74VarArr.length) {
            y74VarArr = (y74[]) Arrays.copyOf(y74VarArr, b() << 1);
            this.a = y74VarArr;
        }
        int b2 = b();
        cy.a.putIntVolatile(this, b, b2 + 1);
        y74VarArr[b2] = y74Var;
        y74Var.b = b2;
        e(b2);
    }

    public final int b() {
        return cy.a.getIntVolatile(this, b);
    }

    public final void c(y74 y74Var) {
        synchronized (this) {
            if (y74Var.b() != null) {
                d(y74Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final y74 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        cy.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                y74 y74Var = objArr[i];
                y74Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (y74Var.compareTo(obj) < 0) {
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
        y74 y74Var2 = objArr[b()];
        y74Var2.getClass();
        y74Var2.d(null);
        y74Var2.b = -1;
        objArr[b()] = null;
        return y74Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            y74[] y74VarArr = this.a;
            y74VarArr.getClass();
            int i2 = (i - 1) / 2;
            y74 y74Var = y74VarArr[i2];
            y74Var.getClass();
            y74 y74Var2 = y74VarArr[i];
            y74Var2.getClass();
            if (y74Var.compareTo(y74Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        y74[] y74VarArr = this.a;
        y74VarArr.getClass();
        y74 y74Var = y74VarArr[i2];
        y74Var.getClass();
        y74 y74Var2 = y74VarArr[i];
        y74Var2.getClass();
        y74VarArr[i] = y74Var;
        y74VarArr[i2] = y74Var2;
        y74Var.b = i;
        y74Var2.b = i2;
    }
}
