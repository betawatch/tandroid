// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class aca {
    public static final aca a;
    public static final aca b;
    public static final /* synthetic */ aca[] c;

    static {
        aca acaVar = new aca("LINE", 0);
        a = acaVar;
        aca acaVar2 = new aca("TAB", 1);
        b = acaVar2;
        c = new aca[]{acaVar, acaVar2};
    }

    public static aca valueOf(String str) {
        return (aca) Enum.valueOf(aca.class, str);
    }

    public static aca[] values() {
        return (aca[]) c.clone();
    }
}
