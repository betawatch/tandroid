// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class eta {
    public static final eta a;
    public static final eta b;
    public static final /* synthetic */ eta[] c;

    static {
        eta etaVar = new eta("CRASHLYTICS", 0);
        a = etaVar;
        eta etaVar2 = new eta("PERFORMANCE", 1);
        b = etaVar2;
        c = new eta[]{etaVar, etaVar2, new eta("MATT_SAYS_HI", 2)};
    }

    public static eta valueOf(String str) {
        return (eta) Enum.valueOf(eta.class, str);
    }

    public static eta[] values() {
        return (eta[]) c.clone();
    }
}
