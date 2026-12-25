// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ru2 {
    public static final ru2 a;
    public static final /* synthetic */ ru2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ru2 EF0;

    static {
        ru2 ru2Var = new ru2("NOT_SET", 0);
        ru2 ru2Var2 = new ru2("EVENT_OVERRIDE", 1);
        a = ru2Var2;
        b = new ru2[]{ru2Var, ru2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, ru2Var);
        sparseArray.put(5, ru2Var2);
    }

    public static ru2 valueOf(String str) {
        return (ru2) Enum.valueOf(ru2.class, str);
    }

    public static ru2[] values() {
        return (ru2[]) b.clone();
    }
}
