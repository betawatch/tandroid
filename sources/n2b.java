// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class n2b {
    public static final n2b a;
    public static final n2b b;
    public static final /* synthetic */ n2b[] c;

    static {
        n2b n2bVar = new n2b("DEFAULT", 0);
        a = n2bVar;
        n2b n2bVar2 = new n2b("RECORDING", 1);
        b = n2bVar2;
        c = new n2b[]{n2bVar, n2bVar2};
    }

    public static n2b valueOf(String str) {
        return (n2b) Enum.valueOf(n2b.class, str);
    }

    public static n2b[] values() {
        return (n2b[]) c.clone();
    }
}
