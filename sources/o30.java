// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class o30 {
    public static final o30 a;
    public static final o30 b;
    public static final /* synthetic */ o30[] c;

    static {
        o30 o30Var = new o30("DISABLED", 0);
        a = o30Var;
        o30 o30Var2 = new o30("RNNOISE", 1);
        b = o30Var2;
        c = new o30[]{o30Var, o30Var2};
    }

    public static o30 valueOf(String str) {
        return (o30) Enum.valueOf(o30.class, str);
    }

    public static o30[] values() {
        return (o30[]) c.clone();
    }
}
