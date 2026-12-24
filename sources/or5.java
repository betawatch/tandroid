// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class or5 {
    public static final or5 a;
    public static final or5 b;
    public static final /* synthetic */ or5[] c;

    static {
        or5 or5Var = new or5("BACK", 0);
        a = or5Var;
        or5 or5Var2 = new or5("MENU", 1);
        b = or5Var2;
        c = new or5[]{or5Var, or5Var2};
    }

    public static or5 valueOf(String str) {
        return (or5) Enum.valueOf(or5.class, str);
    }

    public static or5[] values() {
        return (or5[]) c.clone();
    }
}
