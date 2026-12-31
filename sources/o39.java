// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o39 {
    public static final o39 a;
    public static final /* synthetic */ o39[] b;

    static {
        o39 o39Var = new o39("DEFAULT", 0);
        a = o39Var;
        o39 o39Var2 = new o39("UNMETERED_ONLY", 1);
        o39 o39Var3 = new o39("UNMETERED_OR_DAILY", 2);
        o39 o39Var4 = new o39("FAST_IF_RADIO_AWAKE", 3);
        o39 o39Var5 = new o39("NEVER", 4);
        o39 o39Var6 = new o39("UNRECOGNIZED", 5);
        b = new o39[]{o39Var, o39Var2, o39Var3, o39Var4, o39Var5, o39Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, o39Var);
        sparseArray.put(1, o39Var2);
        sparseArray.put(2, o39Var3);
        sparseArray.put(3, o39Var4);
        sparseArray.put(4, o39Var5);
        sparseArray.put(-1, o39Var6);
    }

    public static o39 valueOf(String str) {
        return (o39) Enum.valueOf(o39.class, str);
    }

    public static o39[] values() {
        return (o39[]) b.clone();
    }
}
