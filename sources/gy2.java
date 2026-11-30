// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gy2 {
    public static final gy2 a;
    public static final gy2 b;
    public static final /* synthetic */ gy2[] c;

    static {
        gy2 gy2Var = new gy2("DEFAULT", 0);
        a = gy2Var;
        gy2 gy2Var2 = new gy2("LAZY", 1);
        gy2 gy2Var3 = new gy2("ATOMIC", 2);
        b = gy2Var3;
        c = new gy2[]{gy2Var, gy2Var2, gy2Var3, new gy2("UNDISPATCHED", 3)};
    }

    public static gy2 valueOf(String str) {
        return (gy2) Enum.valueOf(gy2.class, str);
    }

    public static gy2[] values() {
        return (gy2[]) c.clone();
    }
}
