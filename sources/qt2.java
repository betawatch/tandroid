// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qt2 {
    public static final qt2 a;
    public static final /* synthetic */ qt2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    qt2 EF0;

    static {
        qt2 qt2Var = new qt2("NOT_SET", 0);
        qt2 qt2Var2 = new qt2("EVENT_OVERRIDE", 1);
        a = qt2Var2;
        b = new qt2[]{qt2Var, qt2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, qt2Var);
        sparseArray.put(5, qt2Var2);
    }

    public static qt2 valueOf(String str) {
        return (qt2) Enum.valueOf(qt2.class, str);
    }

    public static qt2[] values() {
        return (qt2[]) b.clone();
    }
}
