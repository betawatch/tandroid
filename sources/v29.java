// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class v29 {
    public static final v29 a;
    public static final v29 b;
    public static final v29 c;
    public static final /* synthetic */ v29[] d;

    static {
        v29 v29Var = new v29("DEFAULT", 0);
        a = v29Var;
        v29 v29Var2 = new v29("VERY_LOW", 1);
        b = v29Var2;
        v29 v29Var3 = new v29("HIGHEST", 2);
        c = v29Var3;
        d = new v29[]{v29Var, v29Var2, v29Var3};
    }

    public static v29 valueOf(String str) {
        return (v29) Enum.valueOf(v29.class, str);
    }

    public static v29[] values() {
        return (v29[]) d.clone();
    }
}
