// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sz2 {
    public static final sz2 a;
    public static final sz2 b;
    public static final /* synthetic */ sz2[] c;

    static {
        sz2 sz2Var = new sz2("DEFAULT", 0);
        a = sz2Var;
        sz2 sz2Var2 = new sz2("LAZY", 1);
        sz2 sz2Var3 = new sz2("ATOMIC", 2);
        b = sz2Var3;
        c = new sz2[]{sz2Var, sz2Var2, sz2Var3, new sz2("UNDISPATCHED", 3)};
    }

    public static sz2 valueOf(String str) {
        return (sz2) Enum.valueOf(sz2.class, str);
    }

    public static sz2[] values() {
        return (sz2[]) c.clone();
    }
}
