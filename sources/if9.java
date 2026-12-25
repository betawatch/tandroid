// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class if9 {
    public static final if9 a;
    public static final /* synthetic */ if9[] b;

    static {
        if9 if9Var = new if9("DEFAULT", 0);
        a = if9Var;
        if9 if9Var2 = new if9("UNMETERED_ONLY", 1);
        if9 if9Var3 = new if9("UNMETERED_OR_DAILY", 2);
        if9 if9Var4 = new if9("FAST_IF_RADIO_AWAKE", 3);
        if9 if9Var5 = new if9("NEVER", 4);
        if9 if9Var6 = new if9("UNRECOGNIZED", 5);
        b = new if9[]{if9Var, if9Var2, if9Var3, if9Var4, if9Var5, if9Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, if9Var);
        sparseArray.put(1, if9Var2);
        sparseArray.put(2, if9Var3);
        sparseArray.put(3, if9Var4);
        sparseArray.put(4, if9Var5);
        sparseArray.put(-1, if9Var6);
    }

    public static if9 valueOf(String str) {
        return (if9) Enum.valueOf(if9.class, str);
    }

    public static if9[] values() {
        return (if9[]) b.clone();
    }
}
