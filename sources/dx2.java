// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dx2 {
    public static final dx2 a;
    public static final /* synthetic */ dx2[] b;

    static {
        dx2 dx2Var = new dx2("COROUTINE_SUSPENDED", 0);
        a = dx2Var;
        b = new dx2[]{dx2Var, new dx2("UNDECIDED", 1), new dx2("RESUMED", 2)};
    }

    public static dx2 valueOf(String str) {
        return (dx2) Enum.valueOf(dx2.class, str);
    }

    public static dx2[] values() {
        return (dx2[]) b.clone();
    }
}
