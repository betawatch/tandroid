// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class o59 {
    public static final o59 a;
    public static final /* synthetic */ o59[] b;

    static {
        o59 o59Var = new o59("DEFAULT", 0);
        a = o59Var;
        b = new o59[]{o59Var, new o59("SIGNED", 1), new o59("FIXED", 2)};
    }

    public static o59 valueOf(String str) {
        return (o59) Enum.valueOf(o59.class, str);
    }

    public static o59[] values() {
        return (o59[]) b.clone();
    }
}
