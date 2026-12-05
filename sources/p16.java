// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p16 {
    public static final /* synthetic */ p16[] a = {new p16("PUBLIC", 0), new p16("PROTECTED", 1), new p16("INTERNAL", 2), new p16("PRIVATE", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    p16 EF5;

    public static p16 valueOf(String str) {
        return (p16) Enum.valueOf(p16.class, str);
    }

    public static p16[] values() {
        return (p16[]) a.clone();
    }
}
