// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cx5 {
    public static final cx5 a;
    public static final cx5 b;
    public static final /* synthetic */ cx5[] c;

    static {
        cx5 cx5Var = new cx5("BACK", 0);
        a = cx5Var;
        cx5 cx5Var2 = new cx5("MENU", 1);
        b = cx5Var2;
        c = new cx5[]{cx5Var, cx5Var2};
    }

    public static cx5 valueOf(String str) {
        return (cx5) Enum.valueOf(cx5.class, str);
    }

    public static cx5[] values() {
        return (cx5[]) c.clone();
    }
}
