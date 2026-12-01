// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
