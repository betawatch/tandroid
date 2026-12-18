// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pe9 {
    public static final pe9 a;
    public static final /* synthetic */ pe9[] b;

    static {
        pe9 pe9Var = new pe9("DEFAULT", 0);
        a = pe9Var;
        pe9 pe9Var2 = new pe9("UNMETERED_ONLY", 1);
        pe9 pe9Var3 = new pe9("UNMETERED_OR_DAILY", 2);
        pe9 pe9Var4 = new pe9("FAST_IF_RADIO_AWAKE", 3);
        pe9 pe9Var5 = new pe9("NEVER", 4);
        pe9 pe9Var6 = new pe9("UNRECOGNIZED", 5);
        b = new pe9[]{pe9Var, pe9Var2, pe9Var3, pe9Var4, pe9Var5, pe9Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, pe9Var);
        sparseArray.put(1, pe9Var2);
        sparseArray.put(2, pe9Var3);
        sparseArray.put(3, pe9Var4);
        sparseArray.put(4, pe9Var5);
        sparseArray.put(-1, pe9Var6);
    }

    public static pe9 valueOf(String str) {
        return (pe9) Enum.valueOf(pe9.class, str);
    }

    public static pe9[] values() {
        return (pe9[]) b.clone();
    }
}
