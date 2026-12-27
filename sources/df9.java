// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class df9 {
    public static final df9 a;
    public static final /* synthetic */ df9[] b;

    static {
        df9 df9Var = new df9("DEFAULT", 0);
        a = df9Var;
        df9 df9Var2 = new df9("UNMETERED_ONLY", 1);
        df9 df9Var3 = new df9("UNMETERED_OR_DAILY", 2);
        df9 df9Var4 = new df9("FAST_IF_RADIO_AWAKE", 3);
        df9 df9Var5 = new df9("NEVER", 4);
        df9 df9Var6 = new df9("UNRECOGNIZED", 5);
        b = new df9[]{df9Var, df9Var2, df9Var3, df9Var4, df9Var5, df9Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, df9Var);
        sparseArray.put(1, df9Var2);
        sparseArray.put(2, df9Var3);
        sparseArray.put(3, df9Var4);
        sparseArray.put(4, df9Var5);
        sparseArray.put(-1, df9Var6);
    }

    public static df9 valueOf(String str) {
        return (df9) Enum.valueOf(df9.class, str);
    }

    public static df9[] values() {
        return (df9[]) b.clone();
    }
}
