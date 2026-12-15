// default package

import android.util.SparseBooleanArray;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class so8 {
    public static final ho4 b;
    public static final ho4 c;
    public final w41 a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            k7f.p(!false);
            sparseBooleanArray.append(i, true);
        }
        k7f.p(!false);
        b = new ho4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            k7f.p(!false);
            sparseBooleanArray2.append(i2, true);
        }
        k7f.p(!false);
        c = new ho4(sparseBooleanArray2);
    }

    public so8(to8 to8Var) {
        w41 w41Var = new w41();
        this.a = w41Var;
        w41Var.c(to8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final to8 b() {
        return new to8(this.a.f());
    }

    public so8() {
        this.a = new w41();
    }
}
