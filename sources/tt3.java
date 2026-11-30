// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tt3 {
    public static final tt3 a;
    public static final tt3 b;
    public static final tt3 c;
    public static final /* synthetic */ tt3[] d;

    static {
        tt3 tt3Var = new tt3("NONE", 0);
        a = tt3Var;
        tt3 tt3Var2 = new tt3("VERTICAL", 1);
        b = tt3Var2;
        tt3 tt3Var3 = new tt3("FULL", 2);
        c = tt3Var3;
        d = new tt3[]{tt3Var, tt3Var2, tt3Var3};
    }

    public static tt3 valueOf(String str) {
        return (tt3) Enum.valueOf(tt3.class, str);
    }

    public static tt3[] values() {
        return (tt3[]) d.clone();
    }
}
