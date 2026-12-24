// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tu2 {
    public static final tu2 a;
    public static final /* synthetic */ tu2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    tu2 EF0;

    static {
        tu2 tu2Var = new tu2("NOT_SET", 0);
        tu2 tu2Var2 = new tu2("EVENT_OVERRIDE", 1);
        a = tu2Var2;
        b = new tu2[]{tu2Var, tu2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, tu2Var);
        sparseArray.put(5, tu2Var2);
    }

    public static tu2 valueOf(String str) {
        return (tu2) Enum.valueOf(tu2.class, str);
    }

    public static tu2[] values() {
        return (tu2[]) b.clone();
    }
}
