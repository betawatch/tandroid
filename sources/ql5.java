// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ql5 {
    public static final ql5 a;
    public static final ql5 b;
    public static final /* synthetic */ ql5[] c;

    static {
        ql5 ql5Var = new ql5("BACK", 0);
        a = ql5Var;
        ql5 ql5Var2 = new ql5("MENU", 1);
        b = ql5Var2;
        c = new ql5[]{ql5Var, ql5Var2};
    }

    public static ql5 valueOf(String str) {
        return (ql5) Enum.valueOf(ql5.class, str);
    }

    public static ql5[] values() {
        return (ql5[]) c.clone();
    }
}
