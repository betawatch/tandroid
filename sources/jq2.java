// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jq2 {
    public static final jq2 a;
    public static final /* synthetic */ jq2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    jq2 EF0;

    static {
        jq2 jq2Var = new jq2("NOT_SET", 0);
        jq2 jq2Var2 = new jq2("EVENT_OVERRIDE", 1);
        a = jq2Var2;
        b = new jq2[]{jq2Var, jq2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, jq2Var);
        sparseArray.put(5, jq2Var2);
    }

    public static jq2 valueOf(String str) {
        return (jq2) Enum.valueOf(jq2.class, str);
    }

    public static jq2[] values() {
        return (jq2[]) b.clone();
    }
}
