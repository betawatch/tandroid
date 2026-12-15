// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fta {
    public static final fta a;
    public static final fta b;
    public static final /* synthetic */ fta[] c;

    static {
        fta ftaVar = new fta("GENERAL", 0);
        a = ftaVar;
        fta ftaVar2 = new fta("FALLBACK", 1);
        b = ftaVar2;
        c = new fta[]{ftaVar, ftaVar2};
    }

    public static fta valueOf(String str) {
        return (fta) Enum.valueOf(fta.class, str);
    }

    public static fta[] values() {
        return (fta[]) c.clone();
    }
}
