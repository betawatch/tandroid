// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ix9 {
    public static final ix9 a;
    public static final ix9 b;
    public static final /* synthetic */ ix9[] c;

    static {
        ix9 ix9Var = new ix9("FRONT", 0);
        a = ix9Var;
        ix9 ix9Var2 = new ix9("BACK", 1);
        b = ix9Var2;
        c = new ix9[]{ix9Var, ix9Var2};
    }

    public static ix9 valueOf(String str) {
        return (ix9) Enum.valueOf(ix9.class, str);
    }

    public static ix9[] values() {
        return (ix9[]) c.clone();
    }
}
