// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class r59 {
    public static final r59 a;
    public static final /* synthetic */ r59[] b;

    static {
        r59 r59Var = new r59("DEFAULT", 0);
        a = r59Var;
        b = new r59[]{r59Var, new r59("SIGNED", 1), new r59("FIXED", 2)};
    }

    public static r59 valueOf(String str) {
        return (r59) Enum.valueOf(r59.class, str);
    }

    public static r59[] values() {
        return (r59[]) b.clone();
    }
}
