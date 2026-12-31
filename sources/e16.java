// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e16 {
    public static final e16 a;
    public static final e16 b;
    public static final e16 c;
    public static final e16 d;
    public static final /* synthetic */ e16[] e;

    static {
        e16 e16Var = new e16("STATE_FULLY_HIDDEN", 0);
        a = e16Var;
        e16 e16Var2 = new e16("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = e16Var2;
        e16 e16Var3 = new e16("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = e16Var3;
        e16 e16Var4 = new e16("STATE_FULLY_VISIBLE", 3);
        d = e16Var4;
        e = new e16[]{e16Var, e16Var2, e16Var3, e16Var4};
    }

    public static e16 valueOf(String str) {
        return (e16) Enum.valueOf(e16.class, str);
    }

    public static e16[] values() {
        return (e16[]) e.clone();
    }
}
