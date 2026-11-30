// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ug9 {
    public static final ug9 a;
    public static final ug9 b;
    public static final ug9 c;
    public static final /* synthetic */ ug9[] d;

    static {
        ug9 ug9Var = new ug9("BY_PRICE", 0);
        a = ug9Var;
        ug9 ug9Var2 = new ug9("BY_DATE", 1);
        b = ug9Var2;
        ug9 ug9Var3 = new ug9("BY_NUMBER", 2);
        c = ug9Var3;
        d = new ug9[]{ug9Var, ug9Var2, ug9Var3};
    }

    public static ug9 valueOf(String str) {
        return (ug9) Enum.valueOf(ug9.class, str);
    }

    public static ug9[] values() {
        return (ug9[]) d.clone();
    }
}
