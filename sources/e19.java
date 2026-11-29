// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class e19 {
    public static final e19 a;
    public static final /* synthetic */ e19[] b;

    static {
        e19 e19Var = new e19("DEFAULT", 0);
        a = e19Var;
        e19 e19Var2 = new e19("UNMETERED_ONLY", 1);
        e19 e19Var3 = new e19("UNMETERED_OR_DAILY", 2);
        e19 e19Var4 = new e19("FAST_IF_RADIO_AWAKE", 3);
        e19 e19Var5 = new e19("NEVER", 4);
        e19 e19Var6 = new e19("UNRECOGNIZED", 5);
        b = new e19[]{e19Var, e19Var2, e19Var3, e19Var4, e19Var5, e19Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, e19Var);
        sparseArray.put(1, e19Var2);
        sparseArray.put(2, e19Var3);
        sparseArray.put(3, e19Var4);
        sparseArray.put(4, e19Var5);
        sparseArray.put(-1, e19Var6);
    }

    public static e19 valueOf(String str) {
        return (e19) Enum.valueOf(e19.class, str);
    }

    public static e19[] values() {
        return (e19[]) b.clone();
    }
}
