// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class d79 {
    public static final d79 a;
    public static final /* synthetic */ d79[] b;

    static {
        d79 d79Var = new d79("DEFAULT", 0);
        a = d79Var;
        d79 d79Var2 = new d79("UNMETERED_ONLY", 1);
        d79 d79Var3 = new d79("UNMETERED_OR_DAILY", 2);
        d79 d79Var4 = new d79("FAST_IF_RADIO_AWAKE", 3);
        d79 d79Var5 = new d79("NEVER", 4);
        d79 d79Var6 = new d79("UNRECOGNIZED", 5);
        b = new d79[]{d79Var, d79Var2, d79Var3, d79Var4, d79Var5, d79Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, d79Var);
        sparseArray.put(1, d79Var2);
        sparseArray.put(2, d79Var3);
        sparseArray.put(3, d79Var4);
        sparseArray.put(4, d79Var5);
        sparseArray.put(-1, d79Var6);
    }

    public static d79 valueOf(String str) {
        return (d79) Enum.valueOf(d79.class, str);
    }

    public static d79[] values() {
        return (d79[]) b.clone();
    }
}
