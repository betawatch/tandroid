// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class as2 {
    public static final as2 a;
    public static final /* synthetic */ as2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    as2 EF0;

    static {
        as2 as2Var = new as2("NOT_SET", 0);
        as2 as2Var2 = new as2("EVENT_OVERRIDE", 1);
        a = as2Var2;
        b = new as2[]{as2Var, as2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, as2Var);
        sparseArray.put(5, as2Var2);
    }

    public static as2 valueOf(String str) {
        return (as2) Enum.valueOf(as2.class, str);
    }

    public static as2[] values() {
        return (as2[]) b.clone();
    }
}
