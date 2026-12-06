// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class r59 {
    public static final r59 a;
    public static final /* synthetic */ r59[] b;

    static {
        r59 r59Var = new r59("DEFAULT", 0);
        a = r59Var;
        r59 r59Var2 = new r59("UNMETERED_ONLY", 1);
        r59 r59Var3 = new r59("UNMETERED_OR_DAILY", 2);
        r59 r59Var4 = new r59("FAST_IF_RADIO_AWAKE", 3);
        r59 r59Var5 = new r59("NEVER", 4);
        r59 r59Var6 = new r59("UNRECOGNIZED", 5);
        b = new r59[]{r59Var, r59Var2, r59Var3, r59Var4, r59Var5, r59Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r59Var);
        sparseArray.put(1, r59Var2);
        sparseArray.put(2, r59Var3);
        sparseArray.put(3, r59Var4);
        sparseArray.put(4, r59Var5);
        sparseArray.put(-1, r59Var6);
    }

    public static r59 valueOf(String str) {
        return (r59) Enum.valueOf(r59.class, str);
    }

    public static r59[] values() {
        return (r59[]) b.clone();
    }
}
