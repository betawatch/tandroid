// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ku2 {
    public static final ku2 a;
    public static final /* synthetic */ ku2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ku2 EF0;

    static {
        ku2 ku2Var = new ku2("NOT_SET", 0);
        ku2 ku2Var2 = new ku2("EVENT_OVERRIDE", 1);
        a = ku2Var2;
        b = new ku2[]{ku2Var, ku2Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, ku2Var);
        sparseArray.put(5, ku2Var2);
    }

    public static ku2 valueOf(String str) {
        return (ku2) Enum.valueOf(ku2.class, str);
    }

    public static ku2[] values() {
        return (ku2[]) b.clone();
    }
}
