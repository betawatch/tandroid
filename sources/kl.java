// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kl {
    public static final kl a;
    public static final kl b;
    public static final /* synthetic */ kl[] c;

    static {
        kl klVar = new kl("STARS", 0);
        a = klVar;
        kl klVar2 = new kl("TON", 1);
        b = klVar2;
        c = new kl[]{klVar, klVar2};
    }

    public static kl valueOf(String str) {
        return (kl) Enum.valueOf(kl.class, str);
    }

    public static kl[] values() {
        return (kl[]) c.clone();
    }
}
