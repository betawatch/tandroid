// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class o16 {
    public static final o16 a;
    public static final o16 b;
    public static final o16 c;
    public static final o16 d;
    public static final /* synthetic */ o16[] e;

    static {
        o16 o16Var = new o16("STATE_FULLY_HIDDEN", 0);
        a = o16Var;
        o16 o16Var2 = new o16("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = o16Var2;
        o16 o16Var3 = new o16("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = o16Var3;
        o16 o16Var4 = new o16("STATE_FULLY_VISIBLE", 3);
        d = o16Var4;
        e = new o16[]{o16Var, o16Var2, o16Var3, o16Var4};
    }

    public static o16 valueOf(String str) {
        return (o16) Enum.valueOf(o16.class, str);
    }

    public static o16[] values() {
        return (o16[]) e.clone();
    }
}
