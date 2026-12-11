// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class o69 {
    public static final o69 a;
    public static final /* synthetic */ o69[] b;

    static {
        o69 o69Var = new o69("DEFAULT", 0);
        a = o69Var;
        o69 o69Var2 = new o69("UNMETERED_ONLY", 1);
        o69 o69Var3 = new o69("UNMETERED_OR_DAILY", 2);
        o69 o69Var4 = new o69("FAST_IF_RADIO_AWAKE", 3);
        o69 o69Var5 = new o69("NEVER", 4);
        o69 o69Var6 = new o69("UNRECOGNIZED", 5);
        b = new o69[]{o69Var, o69Var2, o69Var3, o69Var4, o69Var5, o69Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, o69Var);
        sparseArray.put(1, o69Var2);
        sparseArray.put(2, o69Var3);
        sparseArray.put(3, o69Var4);
        sparseArray.put(4, o69Var5);
        sparseArray.put(-1, o69Var6);
    }

    public static o69 valueOf(String str) {
        return (o69) Enum.valueOf(o69.class, str);
    }

    public static o69[] values() {
        return (o69[]) b.clone();
    }
}
