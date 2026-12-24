// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class q99 {
    public static final q99 a;
    public static final /* synthetic */ q99[] b;

    static {
        q99 q99Var = new q99("DEFAULT", 0);
        a = q99Var;
        q99 q99Var2 = new q99("UNMETERED_ONLY", 1);
        q99 q99Var3 = new q99("UNMETERED_OR_DAILY", 2);
        q99 q99Var4 = new q99("FAST_IF_RADIO_AWAKE", 3);
        q99 q99Var5 = new q99("NEVER", 4);
        q99 q99Var6 = new q99("UNRECOGNIZED", 5);
        b = new q99[]{q99Var, q99Var2, q99Var3, q99Var4, q99Var5, q99Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, q99Var);
        sparseArray.put(1, q99Var2);
        sparseArray.put(2, q99Var3);
        sparseArray.put(3, q99Var4);
        sparseArray.put(4, q99Var5);
        sparseArray.put(-1, q99Var6);
    }

    public static q99 valueOf(String str) {
        return (q99) Enum.valueOf(q99.class, str);
    }

    public static q99[] values() {
        return (q99[]) b.clone();
    }
}
