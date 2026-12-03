// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class c40 {
    public static final c40 a;
    public static final c40 b;
    public static final /* synthetic */ c40[] c;

    static {
        c40 c40Var = new c40("DISABLED", 0);
        a = c40Var;
        c40 c40Var2 = new c40("RNNOISE", 1);
        b = c40Var2;
        c = new c40[]{c40Var, c40Var2};
    }

    public static c40 valueOf(String str) {
        return (c40) Enum.valueOf(c40.class, str);
    }

    public static c40[] values() {
        return (c40[]) c.clone();
    }
}
