// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kmg {
    public static final kmg a;
    public static final /* synthetic */ kmg[] b;

    static {
        kmg kmgVar = new kmg("DEFAULT", 0);
        a = kmgVar;
        b = new kmg[]{kmgVar, new kmg("SIGNED", 1), new kmg("FIXED", 2)};
    }

    public static kmg[] values() {
        return (kmg[]) b.clone();
    }
}
