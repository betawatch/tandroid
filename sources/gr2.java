// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gr2 {
    public static final gr2 a;
    public static final /* synthetic */ gr2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    gr2 EF0;

    static {
        gr2 gr2Var = new gr2("NOT_SET", 0);
        gr2 gr2Var2 = new gr2("EVENT_OVERRIDE", 1);
        a = gr2Var2;
        b = new gr2[]{gr2Var, gr2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, gr2Var);
        sparseArray.put(5, gr2Var2);
    }

    public static gr2 valueOf(String str) {
        return (gr2) Enum.valueOf(gr2.class, str);
    }

    public static gr2[] values() {
        return (gr2[]) b.clone();
    }
}
