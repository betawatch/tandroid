// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lp2 {
    public static final lp2 a;
    public static final /* synthetic */ lp2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    lp2 EF0;

    static {
        lp2 lp2Var = new lp2("NOT_SET", 0);
        lp2 lp2Var2 = new lp2("EVENT_OVERRIDE", 1);
        a = lp2Var2;
        b = new lp2[]{lp2Var, lp2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, lp2Var);
        sparseArray.put(5, lp2Var2);
    }

    public static lp2 valueOf(String str) {
        return (lp2) Enum.valueOf(lp2.class, str);
    }

    public static lp2[] values() {
        return (lp2[]) b.clone();
    }
}
