// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dg9 {
    public static final dg9 a;
    public static final /* synthetic */ dg9[] b;

    static {
        dg9 dg9Var = new dg9("DEFAULT", 0);
        a = dg9Var;
        dg9 dg9Var2 = new dg9("UNMETERED_ONLY", 1);
        dg9 dg9Var3 = new dg9("UNMETERED_OR_DAILY", 2);
        dg9 dg9Var4 = new dg9("FAST_IF_RADIO_AWAKE", 3);
        dg9 dg9Var5 = new dg9("NEVER", 4);
        dg9 dg9Var6 = new dg9("UNRECOGNIZED", 5);
        b = new dg9[]{dg9Var, dg9Var2, dg9Var3, dg9Var4, dg9Var5, dg9Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, dg9Var);
        sparseArray.put(1, dg9Var2);
        sparseArray.put(2, dg9Var3);
        sparseArray.put(3, dg9Var4);
        sparseArray.put(4, dg9Var5);
        sparseArray.put(-1, dg9Var6);
    }

    public static dg9 valueOf(String str) {
        return (dg9) Enum.valueOf(dg9.class, str);
    }

    public static dg9[] values() {
        return (dg9[]) b.clone();
    }
}
