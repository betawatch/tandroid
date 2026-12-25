// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class esa {
    public static final esa a;
    public static final esa b;
    public static final /* synthetic */ esa[] c;

    static {
        esa esaVar = new esa("CRASHLYTICS", 0);
        a = esaVar;
        esa esaVar2 = new esa("PERFORMANCE", 1);
        b = esaVar2;
        c = new esa[]{esaVar, esaVar2, new esa("MATT_SAYS_HI", 2)};
    }

    public static esa valueOf(String str) {
        return (esa) Enum.valueOf(esa.class, str);
    }

    public static esa[] values() {
        return (esa[]) c.clone();
    }
}
