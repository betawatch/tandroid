// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class ryb {
    public static final /* synthetic */ long b = rx.a.objectFieldOffset(ryb.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public d74[] a;

    public final void a(d74 d74Var) {
        d74Var.d((e74) this);
        d74[] d74VarArr = this.a;
        if (d74VarArr == null) {
            d74VarArr = new d74[4];
            this.a = d74VarArr;
        } else if (b() >= d74VarArr.length) {
            d74VarArr = (d74[]) Arrays.copyOf(d74VarArr, b() << 1);
            this.a = d74VarArr;
        }
        int b2 = b();
        rx.a.putIntVolatile(this, b, b2 + 1);
        d74VarArr[b2] = d74Var;
        d74Var.b = b2;
        e(b2);
    }

    public final int b() {
        return rx.a.getIntVolatile(this, b);
    }

    public final void c(d74 d74Var) {
        synchronized (this) {
            if (d74Var.b() != null) {
                d(d74Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final d74 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        rx.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                d74 d74Var = objArr[i];
                d74Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (d74Var.compareTo(obj) < 0) {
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
        d74 d74Var2 = objArr[b()];
        d74Var2.getClass();
        d74Var2.d(null);
        d74Var2.b = -1;
        objArr[b()] = null;
        return d74Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            d74[] d74VarArr = this.a;
            d74VarArr.getClass();
            int i2 = (i - 1) / 2;
            d74 d74Var = d74VarArr[i2];
            d74Var.getClass();
            d74 d74Var2 = d74VarArr[i];
            d74Var2.getClass();
            if (d74Var.compareTo(d74Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        d74[] d74VarArr = this.a;
        d74VarArr.getClass();
        d74 d74Var = d74VarArr[i2];
        d74Var.getClass();
        d74 d74Var2 = d74VarArr[i];
        d74Var2.getClass();
        d74VarArr[i] = d74Var;
        d74VarArr[i2] = d74Var2;
        d74Var.b = i;
        d74Var2.b = i2;
    }
}
