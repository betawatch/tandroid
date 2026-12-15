// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class p79 {
    public static final p79 a;
    public static final /* synthetic */ p79[] b;

    static {
        p79 p79Var = new p79("DEFAULT", 0);
        a = p79Var;
        p79 p79Var2 = new p79("UNMETERED_ONLY", 1);
        p79 p79Var3 = new p79("UNMETERED_OR_DAILY", 2);
        p79 p79Var4 = new p79("FAST_IF_RADIO_AWAKE", 3);
        p79 p79Var5 = new p79("NEVER", 4);
        p79 p79Var6 = new p79("UNRECOGNIZED", 5);
        b = new p79[]{p79Var, p79Var2, p79Var3, p79Var4, p79Var5, p79Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, p79Var);
        sparseArray.put(1, p79Var2);
        sparseArray.put(2, p79Var3);
        sparseArray.put(3, p79Var4);
        sparseArray.put(4, p79Var5);
        sparseArray.put(-1, p79Var6);
    }

    public static p79 valueOf(String str) {
        return (p79) Enum.valueOf(p79.class, str);
    }

    public static p79[] values() {
        return (p79[]) b.clone();
    }
}
