// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qa6 {
    public static final qa6 a;
    public static final qa6 b;
    public static final qa6 c;
    public static final qa6 d;
    public static final /* synthetic */ qa6[] e;

    static {
        qa6 qa6Var = new qa6("STATE_FULLY_HIDDEN", 0);
        a = qa6Var;
        qa6 qa6Var2 = new qa6("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = qa6Var2;
        qa6 qa6Var3 = new qa6("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = qa6Var3;
        qa6 qa6Var4 = new qa6("STATE_FULLY_VISIBLE", 3);
        d = qa6Var4;
        e = new qa6[]{qa6Var, qa6Var2, qa6Var3, qa6Var4};
    }

    public static qa6 valueOf(String str) {
        return (qa6) Enum.valueOf(qa6.class, str);
    }

    public static qa6[] values() {
        return (qa6[]) e.clone();
    }
}
