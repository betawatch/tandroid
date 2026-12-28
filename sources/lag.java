// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lag {
    public static final lag a;
    public static final /* synthetic */ lag[] b;

    static {
        lag lagVar = new lag("DEFAULT", 0);
        a = lagVar;
        b = new lag[]{lagVar, new lag("SIGNED", 1), new lag("FIXED", 2)};
    }

    public static lag[] values() {
        return (lag[]) b.clone();
    }
}
