// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class js2 {
    public static final js2 a;
    public static final /* synthetic */ js2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    js2 EF0;

    static {
        js2 js2Var = new js2("NOT_SET", 0);
        js2 js2Var2 = new js2("EVENT_OVERRIDE", 1);
        a = js2Var2;
        b = new js2[]{js2Var, js2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, js2Var);
        sparseArray.put(5, js2Var2);
    }

    public static js2 valueOf(String str) {
        return (js2) Enum.valueOf(js2.class, str);
    }

    public static js2[] values() {
        return (js2[]) b.clone();
    }
}
