// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class osa {
    public static final osa a;
    public static final osa b;
    public static final /* synthetic */ osa[] c;

    static {
        osa osaVar = new osa("ICON", 0);
        a = osaVar;
        osa osaVar2 = new osa("TEXT", 1);
        b = osaVar2;
        c = new osa[]{osaVar, osaVar2};
    }

    public static osa valueOf(String str) {
        return (osa) Enum.valueOf(osa.class, str);
    }

    public static osa[] values() {
        return (osa[]) c.clone();
    }
}
