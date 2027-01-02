// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class dye {
    public static final /* synthetic */ long b = iy.a.objectFieldOffset(dye.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public q44[] a;

    public final void a(q44 q44Var) {
        q44Var.d((r44) this);
        q44[] q44VarArr = this.a;
        if (q44VarArr == null) {
            q44VarArr = new q44[4];
            this.a = q44VarArr;
        } else if (b() >= q44VarArr.length) {
            q44VarArr = (q44[]) Arrays.copyOf(q44VarArr, b() << 1);
            this.a = q44VarArr;
        }
        int b2 = b();
        iy.a.putIntVolatile(this, b, b2 + 1);
        q44VarArr[b2] = q44Var;
        q44Var.b = b2;
        e(b2);
    }

    public final int b() {
        return iy.a.getIntVolatile(this, b);
    }

    public final void c(q44 q44Var) {
        synchronized (this) {
            if (q44Var.b() != null) {
                d(q44Var.b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (r5.compareTo(r6) >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q44 d(int i) {
        Object[] objArr = this.a;
        objArr.getClass();
        iy.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            f(i, b());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                q44 q44Var = objArr[i];
                q44Var.getClass();
                Object obj = objArr[i2];
                obj.getClass();
                if (q44Var.compareTo(obj) < 0) {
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
        q44 q44Var2 = objArr[b()];
        q44Var2.getClass();
        q44Var2.d(null);
        q44Var2.b = -1;
        objArr[b()] = null;
        return q44Var2;
    }

    public final void e(int i) {
        while (i > 0) {
            q44[] q44VarArr = this.a;
            q44VarArr.getClass();
            int i2 = (i - 1) / 2;
            q44 q44Var = q44VarArr[i2];
            q44Var.getClass();
            q44 q44Var2 = q44VarArr[i];
            q44Var2.getClass();
            if (q44Var.compareTo(q44Var2) <= 0) {
                return;
            }
            f(i, i2);
            i = i2;
        }
    }

    public final void f(int i, int i2) {
        q44[] q44VarArr = this.a;
        q44VarArr.getClass();
        q44 q44Var = q44VarArr[i2];
        q44Var.getClass();
        q44 q44Var2 = q44VarArr[i];
        q44Var2.getClass();
        q44VarArr[i] = q44Var;
        q44VarArr[i2] = q44Var2;
        q44Var.b = i;
        q44Var2.b = i2;
    }
}
