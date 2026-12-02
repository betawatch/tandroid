// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ksd {
    public static final ksd a;
    public static final /* synthetic */ ksd[] b;

    static {
        ksd ksdVar = new ksd("DEFAULT", 0);
        a = ksdVar;
        b = new ksd[]{ksdVar, new ksd("SIGNED", 1), new ksd("FIXED", 2)};
    }

    public static ksd[] values() {
        return (ksd[]) b.clone();
    }
}
