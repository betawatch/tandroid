// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ig9 {
    public static final ig9 a;
    public static final /* synthetic */ ig9[] b;

    static {
        ig9 ig9Var = new ig9("DEFAULT", 0);
        a = ig9Var;
        ig9 ig9Var2 = new ig9("UNMETERED_ONLY", 1);
        ig9 ig9Var3 = new ig9("UNMETERED_OR_DAILY", 2);
        ig9 ig9Var4 = new ig9("FAST_IF_RADIO_AWAKE", 3);
        ig9 ig9Var5 = new ig9("NEVER", 4);
        ig9 ig9Var6 = new ig9("UNRECOGNIZED", 5);
        b = new ig9[]{ig9Var, ig9Var2, ig9Var3, ig9Var4, ig9Var5, ig9Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, ig9Var);
        sparseArray.put(1, ig9Var2);
        sparseArray.put(2, ig9Var3);
        sparseArray.put(3, ig9Var4);
        sparseArray.put(4, ig9Var5);
        sparseArray.put(-1, ig9Var6);
    }

    public static ig9 valueOf(String str) {
        return (ig9) Enum.valueOf(ig9.class, str);
    }

    public static ig9[] values() {
        return (ig9[]) b.clone();
    }
}
