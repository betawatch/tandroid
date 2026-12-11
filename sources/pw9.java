// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pw9 {
    public static final pw9 a;
    public static final pw9 b;
    public static final /* synthetic */ pw9[] c;

    static {
        pw9 pw9Var = new pw9("FRONT", 0);
        a = pw9Var;
        pw9 pw9Var2 = new pw9("BACK", 1);
        b = pw9Var2;
        c = new pw9[]{pw9Var, pw9Var2};
    }

    public static pw9 valueOf(String str) {
        return (pw9) Enum.valueOf(pw9.class, str);
    }

    public static pw9[] values() {
        return (pw9[]) c.clone();
    }
}
