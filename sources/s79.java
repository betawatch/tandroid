// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class s79 {
    public static final s79 a;
    public static final /* synthetic */ s79[] b;

    static {
        s79 s79Var = new s79("DEFAULT", 0);
        a = s79Var;
        s79 s79Var2 = new s79("UNMETERED_ONLY", 1);
        s79 s79Var3 = new s79("UNMETERED_OR_DAILY", 2);
        s79 s79Var4 = new s79("FAST_IF_RADIO_AWAKE", 3);
        s79 s79Var5 = new s79("NEVER", 4);
        s79 s79Var6 = new s79("UNRECOGNIZED", 5);
        b = new s79[]{s79Var, s79Var2, s79Var3, s79Var4, s79Var5, s79Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, s79Var);
        sparseArray.put(1, s79Var2);
        sparseArray.put(2, s79Var3);
        sparseArray.put(3, s79Var4);
        sparseArray.put(4, s79Var5);
        sparseArray.put(-1, s79Var6);
    }

    public static s79 valueOf(String str) {
        return (s79) Enum.valueOf(s79.class, str);
    }

    public static s79[] values() {
        return (s79[]) b.clone();
    }
}
