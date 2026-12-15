// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class cy9 {
    public static final cy9 a;
    public static final cy9 b;
    public static final cy9 c;
    public static final /* synthetic */ cy9[] d;

    static {
        cy9 cy9Var = new cy9("HIGH", 0);
        a = cy9Var;
        cy9 cy9Var2 = new cy9("MEDIUM", 1);
        b = cy9Var2;
        cy9 cy9Var3 = new cy9("LOW", 2);
        c = cy9Var3;
        d = new cy9[]{cy9Var, cy9Var2, cy9Var3};
    }

    public static cy9 valueOf(String str) {
        return (cy9) Enum.valueOf(cy9.class, str);
    }

    public static cy9[] values() {
        return (cy9[]) d.clone();
    }
}
