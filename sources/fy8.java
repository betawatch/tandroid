// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fy8 {
    public static final fy8 a;
    public static final /* synthetic */ fy8[] b;

    static {
        fy8 fy8Var = new fy8("DEFAULT", 0);
        a = fy8Var;
        b = new fy8[]{fy8Var, new fy8("SIGNED", 1), new fy8("FIXED", 2)};
    }

    public static fy8 valueOf(String str) {
        return (fy8) Enum.valueOf(fy8.class, str);
    }

    public static fy8[] values() {
        return (fy8[]) b.clone();
    }
}
