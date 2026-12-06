// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cta {
    public static final cta a;
    public static final cta b;
    public static final /* synthetic */ cta[] c;

    static {
        cta ctaVar = new cta("GLASS", 0);
        a = ctaVar;
        cta ctaVar2 = new cta("ACCENT", 1);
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
