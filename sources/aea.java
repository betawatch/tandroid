// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class aea {
    public static final aea a;
    public static final aea b;
    public static final /* synthetic */ aea[] c;

    static {
        aea aeaVar = new aea("CRASHLYTICS", 0);
        a = aeaVar;
        aea aeaVar2 = new aea("PERFORMANCE", 1);
        b = aeaVar2;
        c = new aea[]{aeaVar, aeaVar2, new aea("MATT_SAYS_HI", 2)};
    }

    public static aea valueOf(String str) {
        return (aea) Enum.valueOf(aea.class, str);
    }

    public static aea[] values() {
        return (aea[]) c.clone();
    }
}
