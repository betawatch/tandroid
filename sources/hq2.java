// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hq2 {
    public static final hq2 a;
    public static final /* synthetic */ hq2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    hq2 EF0;

    static {
        hq2 hq2Var = new hq2("NOT_SET", 0);
        hq2 hq2Var2 = new hq2("EVENT_OVERRIDE", 1);
        a = hq2Var2;
        b = new hq2[]{hq2Var, hq2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, hq2Var);
        sparseArray.put(5, hq2Var2);
    }

    public static hq2 valueOf(String str) {
        return (hq2) Enum.valueOf(hq2.class, str);
    }

    public static hq2[] values() {
        return (hq2[]) b.clone();
    }
}
