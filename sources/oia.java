// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class oia {
    public static final oia a;
    public static final oia b;
    public static final /* synthetic */ oia[] c;

    static {
        oia oiaVar = new oia("CRASHLYTICS", 0);
        a = oiaVar;
        oia oiaVar2 = new oia("PERFORMANCE", 1);
        b = oiaVar2;
        c = new oia[]{oiaVar, oiaVar2, new oia("MATT_SAYS_HI", 2)};
    }

    public static oia valueOf(String str) {
        return (oia) Enum.valueOf(oia.class, str);
    }

    public static oia[] values() {
        return (oia[]) c.clone();
    }
}
