// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nr9 {
    public static final nr9 a;
    public static final nr9 b;
    public static final nr9 c;
    public static final /* synthetic */ nr9[] d;

    static {
        nr9 nr9Var = new nr9("HIGH", 0);
        a = nr9Var;
        nr9 nr9Var2 = new nr9("MEDIUM", 1);
        b = nr9Var2;
        nr9 nr9Var3 = new nr9("LOW", 2);
        c = nr9Var3;
        d = new nr9[]{nr9Var, nr9Var2, nr9Var3};
    }

    public static nr9 valueOf(String str) {
        return (nr9) Enum.valueOf(nr9.class, str);
    }

    public static nr9[] values() {
        return (nr9[]) d.clone();
    }
}
