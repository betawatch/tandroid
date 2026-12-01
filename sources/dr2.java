// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class dr2 {
    public static final dr2 a;
    public static final /* synthetic */ dr2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    dr2 EF0;

    static {
        dr2 dr2Var = new dr2("NOT_SET", 0);
        dr2 dr2Var2 = new dr2("EVENT_OVERRIDE", 1);
        a = dr2Var2;
        b = new dr2[]{dr2Var, dr2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, dr2Var);
        sparseArray.put(5, dr2Var2);
    }

    public static dr2 valueOf(String str) {
        return (dr2) Enum.valueOf(dr2.class, str);
    }

    public static dr2[] values() {
        return (dr2[]) b.clone();
    }
}
