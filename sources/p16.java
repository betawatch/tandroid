// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class p16 {
    public static final p16 a;
    public static final p16 b;
    public static final p16 c;
    public static final p16 d;
    public static final /* synthetic */ p16[] e;

    static {
        p16 p16Var = new p16("STATE_FULLY_HIDDEN", 0);
        a = p16Var;
        p16 p16Var2 = new p16("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = p16Var2;
        p16 p16Var3 = new p16("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = p16Var3;
        p16 p16Var4 = new p16("STATE_FULLY_VISIBLE", 3);
        d = p16Var4;
        e = new p16[]{p16Var, p16Var2, p16Var3, p16Var4};
    }

    public static p16 valueOf(String str) {
        return (p16) Enum.valueOf(p16.class, str);
    }

    public static p16[] values() {
        return (p16[]) e.clone();
    }
}
