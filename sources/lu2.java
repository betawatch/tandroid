// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lu2 {
    public static final lu2 a;
    public static final /* synthetic */ lu2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    lu2 EF0;

    static {
        lu2 lu2Var = new lu2("NOT_SET", 0);
        lu2 lu2Var2 = new lu2("EVENT_OVERRIDE", 1);
        a = lu2Var2;
        b = new lu2[]{lu2Var, lu2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, lu2Var);
        sparseArray.put(5, lu2Var2);
    }

    public static lu2 valueOf(String str) {
        return (lu2) Enum.valueOf(lu2.class, str);
    }

    public static lu2[] values() {
        return (lu2[]) b.clone();
    }
}
