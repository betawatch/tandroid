// default package

import android.util.SparseBooleanArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uv8 {
    public static final zs4 b;
    public static final zs4 c;
    public final g61 a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            v2h.q(!false);
            sparseBooleanArray.append(i, true);
        }
        v2h.q(!false);
        b = new zs4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            v2h.q(!false);
            sparseBooleanArray2.append(i2, true);
        }
        v2h.q(!false);
        c = new zs4(sparseBooleanArray2);
    }

    public uv8(vv8 vv8Var) {
        g61 g61Var = new g61();
        this.a = g61Var;
        g61Var.c(vv8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final vv8 b() {
        return new vv8(this.a.f());
    }

    public uv8() {
        this.a = new g61();
    }
}
