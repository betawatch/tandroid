// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class p1c {
    public static final /* synthetic */ long b = cy.a.objectFieldOffset(p1c.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public b84[] a;

    public final void a(b84 b84Var) {
        b84Var.d((c84) this);
        b84[] b84VarArr = this.a;
        if (b84VarArr == null) {
            b84VarArr = new b84[4];
            this.a = b84VarArr;
        } else if (b() >= b84VarArr.length) {
            b84VarArr = (b84[]) Arrays.copyOf(b84VarArr, b() << 1);
            this.a = b84VarArr;
        }
        int b2 = b();
        cy.a.putIntVolatile(this, b, b2 + 1);
        b84VarArr[b2] = b84Var;
        b84Var.b = b2;
        e(b2);
    }

    public final int b() {
        return cy.a.getIntVolatile(this, b);
    }

    public final void c(b84 b84Var) {
        synchronized (this) {
            if (b84Var.b() != null) {
                d(b84Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b84 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        cy.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                b84 b84Var = objArr[i];
                b84Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (b84Var.compareTo(obj) < 0) {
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
        b84 b84Var2 = objArr[b()];
        b84Var2.getClass();
        b84Var2.d(null);
        b84Var2.b = -1;
        objArr[b()] = null;
        return b84Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            b84[] b84VarArr = this.a;
            b84VarArr.getClass();
            int i2 = (i - 1) / 2;
            b84 b84Var = b84VarArr[i2];
            b84Var.getClass();
            b84 b84Var2 = b84VarArr[i];
            b84Var2.getClass();
            if (b84Var.compareTo(b84Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        b84[] b84VarArr = this.a;
        b84VarArr.getClass();
        b84 b84Var = b84VarArr[i2];
        b84Var.getClass();
        b84 b84Var2 = b84VarArr[i];
        b84Var2.getClass();
        b84VarArr[i] = b84Var;
        b84VarArr[i2] = b84Var2;
        b84Var.b = i;
        b84Var2.b = i2;
    }
}
