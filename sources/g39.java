// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class g39 {
    public static final g39 a;
    public static final /* synthetic */ g39[] b;

    static {
        g39 g39Var = new g39("DEFAULT", 0);
        a = g39Var;
        g39 g39Var2 = new g39("UNMETERED_ONLY", 1);
        g39 g39Var3 = new g39("UNMETERED_OR_DAILY", 2);
        g39 g39Var4 = new g39("FAST_IF_RADIO_AWAKE", 3);
        g39 g39Var5 = new g39("NEVER", 4);
        g39 g39Var6 = new g39("UNRECOGNIZED", 5);
        b = new g39[]{g39Var, g39Var2, g39Var3, g39Var4, g39Var5, g39Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, g39Var);
        sparseArray.put(1, g39Var2);
        sparseArray.put(2, g39Var3);
        sparseArray.put(3, g39Var4);
        sparseArray.put(4, g39Var5);
        sparseArray.put(-1, g39Var6);
    }

    public static g39 valueOf(String str) {
        return (g39) Enum.valueOf(g39.class, str);
    }

    public static g39[] values() {
        return (g39[]) b.clone();
    }
}
