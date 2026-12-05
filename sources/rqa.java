// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rqa {
    public static final rqa a;
    public static final rqa b;
    public static final /* synthetic */ rqa[] c;

    static {
        rqa rqaVar = new rqa("GENERAL", 0);
        a = rqaVar;
        rqa rqaVar2 = new rqa("FALLBACK", 1);
        b = rqaVar2;
        c = new rqa[]{rqaVar, rqaVar2};
    }

    public static rqa valueOf(String str) {
        return (rqa) Enum.valueOf(rqa.class, str);
    }

    public static rqa[] values() {
        return (rqa[]) c.clone();
    }
}
