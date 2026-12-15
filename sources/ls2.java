// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ls2 {
    public static final ls2 a;
    public static final /* synthetic */ ls2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ls2 EF0;

    static {
        ls2 ls2Var = new ls2("NOT_SET", 0);
        ls2 ls2Var2 = new ls2("EVENT_OVERRIDE", 1);
        a = ls2Var2;
        b = new ls2[]{ls2Var, ls2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, ls2Var);
        sparseArray.put(5, ls2Var2);
    }

    public static ls2 valueOf(String str) {
        return (ls2) Enum.valueOf(ls2.class, str);
    }

    public static ls2[] values() {
        return (ls2[]) b.clone();
    }
}
