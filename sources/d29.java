// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class d29 {
    public static final d29 a;
    public static final /* synthetic */ d29[] b;

    static {
        d29 d29Var = new d29("DEFAULT", 0);
        a = d29Var;
        d29 d29Var2 = new d29("UNMETERED_ONLY", 1);
        d29 d29Var3 = new d29("UNMETERED_OR_DAILY", 2);
        d29 d29Var4 = new d29("FAST_IF_RADIO_AWAKE", 3);
        d29 d29Var5 = new d29("NEVER", 4);
        d29 d29Var6 = new d29("UNRECOGNIZED", 5);
        b = new d29[]{d29Var, d29Var2, d29Var3, d29Var4, d29Var5, d29Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, d29Var);
        sparseArray.put(1, d29Var2);
        sparseArray.put(2, d29Var3);
        sparseArray.put(3, d29Var4);
        sparseArray.put(4, d29Var5);
        sparseArray.put(-1, d29Var6);
    }

    public static d29 valueOf(String str) {
        return (d29) Enum.valueOf(d29.class, str);
    }

    public static d29[] values() {
        return (d29[]) b.clone();
    }
}
