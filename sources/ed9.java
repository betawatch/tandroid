// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ed9 {
    public static final ed9 a;
    public static final /* synthetic */ ed9[] b;

    static {
        ed9 ed9Var = new ed9("DEFAULT", 0);
        a = ed9Var;
        b = new ed9[]{ed9Var, new ed9("SIGNED", 1), new ed9("FIXED", 2)};
    }

    public static ed9 valueOf(String str) {
        return (ed9) Enum.valueOf(ed9.class, str);
    }

    public static ed9[] values() {
        return (ed9[]) b.clone();
    }
}
