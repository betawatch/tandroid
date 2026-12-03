// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qr2 {
    public static final qr2 a;
    public static final /* synthetic */ qr2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    qr2 EF0;

    static {
        qr2 qr2Var = new qr2("NOT_SET", 0);
        qr2 qr2Var2 = new qr2("EVENT_OVERRIDE", 1);
        a = qr2Var2;
        b = new qr2[]{qr2Var, qr2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, qr2Var);
        sparseArray.put(5, qr2Var2);
    }

    public static qr2 valueOf(String str) {
        return (qr2) Enum.valueOf(qr2.class, str);
    }

    public static qr2[] values() {
        return (qr2[]) b.clone();
    }
}
