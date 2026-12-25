// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d04 {
    public static final d04 a;
    public static final d04 b;
    public static final d04 c;
    public static final /* synthetic */ d04[] d;

    static {
        d04 d04Var = new d04("NONE", 0);
        a = d04Var;
        d04 d04Var2 = new d04("VERTICAL", 1);
        b = d04Var2;
        d04 d04Var3 = new d04("FULL", 2);
        c = d04Var3;
        d = new d04[]{d04Var, d04Var2, d04Var3};
    }

    public static d04 valueOf(String str) {
        return (d04) Enum.valueOf(d04.class, str);
    }

    public static d04[] values() {
        return (d04[]) d.clone();
    }
}
