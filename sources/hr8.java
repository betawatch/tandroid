// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class hr8 {
    public static final hr8 a;
    public static final hr8 b;
    public static final hr8 c;
    public static final /* synthetic */ hr8[] d;

    static {
        hr8 hr8Var = new hr8("DEFAULT", 0);
        a = hr8Var;
        hr8 hr8Var2 = new hr8("VERY_LOW", 1);
        b = hr8Var2;
        hr8 hr8Var3 = new hr8("HIGHEST", 2);
        c = hr8Var3;
        d = new hr8[]{hr8Var, hr8Var2, hr8Var3};
    }

    public static hr8 valueOf(String str) {
        return (hr8) Enum.valueOf(hr8.class, str);
    }

    public static hr8[] values() {
        return (hr8[]) d.clone();
    }
}
