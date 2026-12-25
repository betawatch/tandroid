// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class r23 {
    public static final r23 a;
    public static final /* synthetic */ r23[] b;

    static {
        r23 r23Var = new r23("COROUTINE_SUSPENDED", 0);
        a = r23Var;
        b = new r23[]{r23Var, new r23("UNDECIDED", 1), new r23("RESUMED", 2)};
    }

    public static r23 valueOf(String str) {
        return (r23) Enum.valueOf(r23.class, str);
    }

    public static r23[] values() {
        return (r23[]) b.clone();
    }
}
