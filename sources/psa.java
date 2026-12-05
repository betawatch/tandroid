// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class psa {
    public static final psa a;
    public static final psa b;
    public static final /* synthetic */ psa[] c;

    static {
        psa psaVar = new psa("GLASS", 0);
        a = psaVar;
        psa psaVar2 = new psa("ACCENT", 1);
        b = psaVar2;
        c = new psa[]{psaVar, psaVar2};
    }

    public static psa valueOf(String str) {
        return (psa) Enum.valueOf(psa.class, str);
    }

    public static psa[] values() {
        return (psa[]) c.clone();
    }
}
