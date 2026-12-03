// default package

import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class axb {
    public static final /* synthetic */ long b = rx.a.objectFieldOffset(axb.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public e74[] a;

    public final void a(e74 e74Var) {
        e74Var.d((f74) this);
        e74[] e74VarArr = this.a;
        if (e74VarArr == null) {
            e74VarArr = new e74[4];
            this.a = e74VarArr;
        } else if (b() >= e74VarArr.length) {
            e74VarArr = (e74[]) Arrays.copyOf(e74VarArr, b() << 1);
            this.a = e74VarArr;
        }
        int b2 = b();
        rx.a.putIntVolatile(this, b, b2 + 1);
        e74VarArr[b2] = e74Var;
        e74Var.b = b2;
        e(b2);
    }

    public final int b() {
        return rx.a.getIntVolatile(this, b);
    }

    public final void c(e74 e74Var) {
        synchronized (this) {
            if (e74Var.b() != null) {
                d(e74Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e74 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        rx.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                e74 e74Var = objArr[i];
                e74Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (e74Var.compareTo(obj) < 0) {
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
        e74 e74Var2 = objArr[b()];
        e74Var2.getClass();
        e74Var2.d(null);
        e74Var2.b = -1;
        objArr[b()] = null;
        return e74Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            e74[] e74VarArr = this.a;
            e74VarArr.getClass();
            int i2 = (i - 1) / 2;
            e74 e74Var = e74VarArr[i2];
            e74Var.getClass();
            e74 e74Var2 = e74VarArr[i];
            e74Var2.getClass();
            if (e74Var.compareTo(e74Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        e74[] e74VarArr = this.a;
        e74VarArr.getClass();
        e74 e74Var = e74VarArr[i2];
        e74Var.getClass();
        e74 e74Var2 = e74VarArr[i];
        e74Var2.getClass();
        e74VarArr[i] = e74Var;
        e74VarArr[i2] = e74Var2;
        e74Var.b = i;
        e74Var2.b = i2;
    }
}
