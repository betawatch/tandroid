// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class h39 {
    public static final h39 a;
    public static final /* synthetic */ h39[] b;

    static {
        h39 h39Var = new h39("DEFAULT", 0);
        a = h39Var;
        h39 h39Var2 = new h39("UNMETERED_ONLY", 1);
        h39 h39Var3 = new h39("UNMETERED_OR_DAILY", 2);
        h39 h39Var4 = new h39("FAST_IF_RADIO_AWAKE", 3);
        h39 h39Var5 = new h39("NEVER", 4);
        h39 h39Var6 = new h39("UNRECOGNIZED", 5);
        b = new h39[]{h39Var, h39Var2, h39Var3, h39Var4, h39Var5, h39Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, h39Var);
        sparseArray.put(1, h39Var2);
        sparseArray.put(2, h39Var3);
        sparseArray.put(3, h39Var4);
        sparseArray.put(4, h39Var5);
        sparseArray.put(-1, h39Var6);
    }

    public static h39 valueOf(String str) {
        return (h39) Enum.valueOf(h39.class, str);
    }

    public static h39[] values() {
        return (h39[]) b.clone();
    }
}
