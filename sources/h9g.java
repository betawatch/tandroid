// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class h9g {
    public static final h9g a;
    public static final /* synthetic */ h9g[] b;

    static {
        h9g h9gVar = new h9g("DEFAULT", 0);
        a = h9gVar;
        b = new h9g[]{h9gVar, new h9g("SIGNED", 1), new h9g("FIXED", 2)};
    }

    public static h9g[] values() {
        return (h9g[]) b.clone();
    }
}
