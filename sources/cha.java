// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cha {
    public static final cha a;
    public static final cha b;
    public static final /* synthetic */ cha[] c;

    static {
        cha chaVar = new cha("CRASHLYTICS", 0);
        a = chaVar;
        cha chaVar2 = new cha("PERFORMANCE", 1);
        b = chaVar2;
        c = new cha[]{chaVar, chaVar2, new cha("MATT_SAYS_HI", 2)};
    }

    public static cha valueOf(String str) {
        return (cha) Enum.valueOf(cha.class, str);
    }

    public static cha[] values() {
        return (cha[]) c.clone();
    }
}
