// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class nac {
    public static final /* synthetic */ long b = ez.a.objectFieldOffset(nac.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public cc4[] a;

    public final void a(cc4 cc4Var) {
        cc4Var.d((dc4) this);
        cc4[] cc4VarArr = this.a;
        if (cc4VarArr == null) {
            cc4VarArr = new cc4[4];
            this.a = cc4VarArr;
        } else if (b() >= cc4VarArr.length) {
            cc4VarArr = (cc4[]) Arrays.copyOf(cc4VarArr, b() << 1);
            this.a = cc4VarArr;
        }
        int b2 = b();
        ez.a.putIntVolatile(this, b, b2 + 1);
        cc4VarArr[b2] = cc4Var;
        cc4Var.b = b2;
        e(b2);
    }

    public final int b() {
        return ez.a.getIntVolatile(this, b);
    }

    public final void c(cc4 cc4Var) {
        synchronized (this) {
            if (cc4Var.b() != null) {
                d(cc4Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cc4 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        ez.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                cc4 cc4Var = objArr[i];
                cc4Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (cc4Var.compareTo(obj) < 0) {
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
        cc4 cc4Var2 = objArr[b()];
        cc4Var2.getClass();
        cc4Var2.d(null);
        cc4Var2.b = -1;
        objArr[b()] = null;
        return cc4Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            cc4[] cc4VarArr = this.a;
            cc4VarArr.getClass();
            int i2 = (i - 1) / 2;
            cc4 cc4Var = cc4VarArr[i2];
            cc4Var.getClass();
            cc4 cc4Var2 = cc4VarArr[i];
            cc4Var2.getClass();
            if (cc4Var.compareTo(cc4Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        cc4[] cc4VarArr = this.a;
        cc4VarArr.getClass();
        cc4 cc4Var = cc4VarArr[i2];
        cc4Var.getClass();
        cc4 cc4Var2 = cc4VarArr[i];
        cc4Var2.getClass();
        cc4VarArr[i] = cc4Var;
        cc4VarArr[i2] = cc4Var2;
        cc4Var.b = i;
        cc4Var2.b = i2;
    }
}
