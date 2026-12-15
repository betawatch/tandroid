// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class t79 {
    public static final t79 a;
    public static final /* synthetic */ t79[] b;

    static {
        t79 t79Var = new t79("DEFAULT", 0);
        a = t79Var;
        t79 t79Var2 = new t79("UNMETERED_ONLY", 1);
        t79 t79Var3 = new t79("UNMETERED_OR_DAILY", 2);
        t79 t79Var4 = new t79("FAST_IF_RADIO_AWAKE", 3);
        t79 t79Var5 = new t79("NEVER", 4);
        t79 t79Var6 = new t79("UNRECOGNIZED", 5);
        b = new t79[]{t79Var, t79Var2, t79Var3, t79Var4, t79Var5, t79Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, t79Var);
        sparseArray.put(1, t79Var2);
        sparseArray.put(2, t79Var3);
        sparseArray.put(3, t79Var4);
        sparseArray.put(4, t79Var5);
        sparseArray.put(-1, t79Var6);
    }

    public static t79 valueOf(String str) {
        return (t79) Enum.valueOf(t79.class, str);
    }

    public static t79[] values() {
        return (t79[]) b.clone();
    }
}
