// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class t06 {
    public static final t06 a;
    public static final t06 b;
    public static final t06 c;
    public static final t06 d;
    public static final /* synthetic */ t06[] e;

    static {
        t06 t06Var = new t06("STATE_FULLY_HIDDEN", 0);
        a = t06Var;
        t06 t06Var2 = new t06("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = t06Var2;
        t06 t06Var3 = new t06("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = t06Var3;
        t06 t06Var4 = new t06("STATE_FULLY_VISIBLE", 3);
        d = t06Var4;
        e = new t06[]{t06Var, t06Var2, t06Var3, t06Var4};
    }

    public static t06 valueOf(String str) {
        return (t06) Enum.valueOf(t06.class, str);
    }

    public static t06[] values() {
        return (t06[]) e.clone();
    }
}
