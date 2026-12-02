// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class rn5 {
    public static final rn5 a;
    public static final rn5 b;
    public static final /* synthetic */ rn5[] c;

    static {
        rn5 rn5Var = new rn5("BACK", 0);
        a = rn5Var;
        rn5 rn5Var2 = new rn5("MENU", 1);
        b = rn5Var2;
        c = new rn5[]{rn5Var, rn5Var2};
    }

    public static rn5 valueOf(String str) {
        return (rn5) Enum.valueOf(rn5.class, str);
    }

    public static rn5[] values() {
        return (rn5[]) c.clone();
    }
}
