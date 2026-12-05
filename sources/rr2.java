// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rr2 {
    public static final rr2 a;
    public static final /* synthetic */ rr2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    rr2 EF0;

    static {
        rr2 rr2Var = new rr2("NOT_SET", 0);
        rr2 rr2Var2 = new rr2("EVENT_OVERRIDE", 1);
        a = rr2Var2;
        b = new rr2[]{rr2Var, rr2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, rr2Var);
        sparseArray.put(5, rr2Var2);
    }

    public static rr2 valueOf(String str) {
        return (rr2) Enum.valueOf(rr2.class, str);
    }

    public static rr2[] values() {
        return (rr2[]) b.clone();
    }
}
