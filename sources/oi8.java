// default package

import android.util.SparseBooleanArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oi8 {
    public static final xk4 b;
    public static final xk4 c;
    public final n41 a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            d7i.q(!false);
            sparseBooleanArray.append(i, true);
        }
        d7i.q(!false);
        b = new xk4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            d7i.q(!false);
            sparseBooleanArray2.append(i2, true);
        }
        d7i.q(!false);
        c = new xk4(sparseBooleanArray2);
    }

    public oi8(pi8 pi8Var) {
        n41 n41Var = new n41();
        this.a = n41Var;
        n41Var.e(pi8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.c(i);
        }
    }

    public final pi8 b() {
        return new pi8(this.a.p());
    }

    public oi8() {
        this.a = new n41();
    }
}
