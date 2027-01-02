// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f09 {
    public static final f09 a;
    public static final /* synthetic */ f09[] b;

    static {
        f09 f09Var = new f09("DEFAULT", 0);
        a = f09Var;
        f09 f09Var2 = new f09("UNMETERED_ONLY", 1);
        f09 f09Var3 = new f09("UNMETERED_OR_DAILY", 2);
        f09 f09Var4 = new f09("FAST_IF_RADIO_AWAKE", 3);
        f09 f09Var5 = new f09("NEVER", 4);
        f09 f09Var6 = new f09("UNRECOGNIZED", 5);
        b = new f09[]{f09Var, f09Var2, f09Var3, f09Var4, f09Var5, f09Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, f09Var);
        sparseArray.put(1, f09Var2);
        sparseArray.put(2, f09Var3);
        sparseArray.put(3, f09Var4);
        sparseArray.put(4, f09Var5);
        sparseArray.put(-1, f09Var6);
    }

    public static f09 valueOf(String str) {
        return (f09) Enum.valueOf(f09.class, str);
    }

    public static f09[] values() {
        return (f09[]) b.clone();
    }
}
