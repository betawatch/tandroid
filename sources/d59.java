// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class d59 {
    public static final d59 a;
    public static final /* synthetic */ d59[] b;

    static {
        d59 d59Var = new d59("DEFAULT", 0);
        a = d59Var;
        b = new d59[]{d59Var, new d59("SIGNED", 1), new d59("FIXED", 2)};
    }

    public static d59 valueOf(String str) {
        return (d59) Enum.valueOf(d59.class, str);
    }

    public static d59[] values() {
        return (d59[]) b.clone();
    }
}
