// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cld {
    public static final cld a;
    public static final /* synthetic */ cld[] b;

    static {
        cld cldVar = new cld("DEFAULT", 0);
        a = cldVar;
        b = new cld[]{cldVar, new cld("SIGNED", 1), new cld("FIXED", 2)};
    }

    public static cld[] values() {
        return (cld[]) b.clone();
    }
}
