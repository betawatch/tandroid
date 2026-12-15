// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class by9 {
    public static final by9 a;
    public static final by9 b;
    public static final /* synthetic */ by9[] c;

    static {
        by9 by9Var = new by9("FRONT", 0);
        a = by9Var;
        by9 by9Var2 = new by9("BACK", 1);
        b = by9Var2;
        c = new by9[]{by9Var, by9Var2};
    }

    public static by9 valueOf(String str) {
        return (by9) Enum.valueOf(by9.class, str);
    }

    public static by9[] values() {
        return (by9[]) c.clone();
    }
}
