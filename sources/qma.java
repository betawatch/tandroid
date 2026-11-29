// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qma {
    public static final qma a;
    public static final qma b;
    public static final /* synthetic */ qma[] c;

    static {
        qma qmaVar = new qma("GENERAL", 0);
        a = qmaVar;
        qma qmaVar2 = new qma("FALLBACK", 1);
        b = qmaVar2;
        c = new qma[]{qmaVar, qmaVar2};
    }

    public static qma valueOf(String str) {
        return (qma) Enum.valueOf(qma.class, str);
    }

    public static qma[] values() {
        return (qma[]) c.clone();
    }
}
