// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class su8 {
    public static final su8 a;
    public static final su8 b;
    public static final su8 c;
    public static final /* synthetic */ su8[] d;

    static {
        su8 su8Var = new su8("DEFAULT", 0);
        a = su8Var;
        su8 su8Var2 = new su8("VERY_LOW", 1);
        b = su8Var2;
        su8 su8Var3 = new su8("HIGHEST", 2);
        c = su8Var3;
        d = new su8[]{su8Var, su8Var2, su8Var3};
    }

    public static su8 valueOf(String str) {
        return (su8) Enum.valueOf(su8.class, str);
    }

    public static su8[] values() {
        return (su8[]) d.clone();
    }
}
