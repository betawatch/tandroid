// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cta {
    public static final cta a;
    public static final cta b;
    public static final /* synthetic */ cta[] c;

    static {
        cta ctaVar = new cta("GENERAL", 0);
        a = ctaVar;
        cta ctaVar2 = new cta("FALLBACK", 1);
        b = ctaVar2;
        c = new cta[]{ctaVar, ctaVar2};
    }

    public static cta valueOf(String str) {
        return (cta) Enum.valueOf(cta.class, str);
    }

    public static cta[] values() {
        return (cta[]) c.clone();
    }
}
