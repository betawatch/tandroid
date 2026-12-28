// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gkg {
    public static final gkg a;
    public static final /* synthetic */ gkg[] b;

    static {
        gkg gkgVar = new gkg("DEFAULT", 0);
        a = gkgVar;
        b = new gkg[]{gkgVar, new gkg("SIGNED", 1), new gkg("FIXED", 2)};
    }

    public static gkg[] values() {
        return (gkg[]) b.clone();
    }
}
