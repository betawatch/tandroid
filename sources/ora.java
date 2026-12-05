// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ora {
    public static final ora a;
    public static final ora b;
    public static final /* synthetic */ ora[] c;

    static {
        ora oraVar = new ora("DEFAULT", 0);
        a = oraVar;
        ora oraVar2 = new ora("RECORDING", 1);
        b = oraVar2;
        c = new ora[]{oraVar, oraVar2};
    }

    public static ora valueOf(String str) {
        return (ora) Enum.valueOf(ora.class, str);
    }

    public static ora[] values() {
        return (ora[]) c.clone();
    }
}
