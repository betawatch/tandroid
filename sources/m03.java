// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class m03 {
    public static final m03 a;
    public static final /* synthetic */ m03[] b;

    static {
        m03 m03Var = new m03("COROUTINE_SUSPENDED", 0);
        a = m03Var;
        b = new m03[]{m03Var, new m03("UNDECIDED", 1), new m03("RESUMED", 2)};
    }

    public static m03 valueOf(String str) {
        return (m03) Enum.valueOf(m03.class, str);
    }

    public static m03[] values() {
        return (m03[]) b.clone();
    }
}
