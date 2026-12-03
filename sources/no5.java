// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class no5 {
    public static final no5 a;
    public static final no5 b;
    public static final /* synthetic */ no5[] c;

    static {
        no5 no5Var = new no5("BACK", 0);
        a = no5Var;
        no5 no5Var2 = new no5("MENU", 1);
        b = no5Var2;
        c = new no5[]{no5Var, no5Var2};
    }

    public static no5 valueOf(String str) {
        return (no5) Enum.valueOf(no5.class, str);
    }

    public static no5[] values() {
        return (no5[]) c.clone();
    }
}
