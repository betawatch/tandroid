// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class szb {
    public static final /* synthetic */ long b = cy.a.objectFieldOffset(szb.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public l74[] a;

    public final void a(l74 l74Var) {
        l74Var.d((m74) this);
        l74[] l74VarArr = this.a;
        if (l74VarArr == null) {
            l74VarArr = new l74[4];
            this.a = l74VarArr;
        } else if (b() >= l74VarArr.length) {
            l74VarArr = (l74[]) Arrays.copyOf(l74VarArr, b() << 1);
            this.a = l74VarArr;
        }
        int b2 = b();
        cy.a.putIntVolatile(this, b, b2 + 1);
        l74VarArr[b2] = l74Var;
        l74Var.b = b2;
        e(b2);
    }

    public final int b() {
        return cy.a.getIntVolatile(this, b);
    }

    public final void c(l74 l74Var) {
        synchronized (this) {
            if (l74Var.b() != null) {
                d(l74Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final l74 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        cy.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                l74 l74Var = objArr[i];
                l74Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (l74Var.compareTo(obj) < 0) {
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
        l74 l74Var2 = objArr[b()];
        l74Var2.getClass();
        l74Var2.d(null);
        l74Var2.b = -1;
        objArr[b()] = null;
        return l74Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            l74[] l74VarArr = this.a;
            l74VarArr.getClass();
            int i2 = (i - 1) / 2;
            l74 l74Var = l74VarArr[i2];
            l74Var.getClass();
            l74 l74Var2 = l74VarArr[i];
            l74Var2.getClass();
            if (l74Var.compareTo(l74Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        l74[] l74VarArr = this.a;
        l74VarArr.getClass();
        l74 l74Var = l74VarArr[i2];
        l74Var.getClass();
        l74 l74Var2 = l74VarArr[i];
        l74Var2.getClass();
        l74VarArr[i] = l74Var;
        l74VarArr[i2] = l74Var2;
        l74Var.b = i;
        l74Var2.b = i2;
    }
}
