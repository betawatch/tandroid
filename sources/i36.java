// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class i36 {
    public static final i36 a;
    public static final i36 b;
    public static final i36 c;
    public static final i36 d;
    public static final /* synthetic */ i36[] e;

    static {
        i36 i36Var = new i36("STATE_FULLY_HIDDEN", 0);
        a = i36Var;
        i36 i36Var2 = new i36("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = i36Var2;
        i36 i36Var3 = new i36("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = i36Var3;
        i36 i36Var4 = new i36("STATE_FULLY_VISIBLE", 3);
        d = i36Var4;
        e = new i36[]{i36Var, i36Var2, i36Var3, i36Var4};
    }

    public static i36 valueOf(String str) {
        return (i36) Enum.valueOf(i36.class, str);
    }

    public static i36[] values() {
        return (i36[]) e.clone();
    }
}
