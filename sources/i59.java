// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class i59 {
    public static final i59 a;
    public static final /* synthetic */ i59[] b;

    static {
        i59 i59Var = new i59("DEFAULT", 0);
        a = i59Var;
        i59 i59Var2 = new i59("UNMETERED_ONLY", 1);
        i59 i59Var3 = new i59("UNMETERED_OR_DAILY", 2);
        i59 i59Var4 = new i59("FAST_IF_RADIO_AWAKE", 3);
        i59 i59Var5 = new i59("NEVER", 4);
        i59 i59Var6 = new i59("UNRECOGNIZED", 5);
        b = new i59[]{i59Var, i59Var2, i59Var3, i59Var4, i59Var5, i59Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, i59Var);
        sparseArray.put(1, i59Var2);
        sparseArray.put(2, i59Var3);
        sparseArray.put(3, i59Var4);
        sparseArray.put(4, i59Var5);
        sparseArray.put(-1, i59Var6);
    }

    public static i59 valueOf(String str) {
        return (i59) Enum.valueOf(i59.class, str);
    }

    public static i59[] values() {
        return (i59[]) b.clone();
    }
}
