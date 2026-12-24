// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class g1e {
    public static final g1e a;
    public static final /* synthetic */ g1e[] b;

    static {
        g1e g1eVar = new g1e("DEFAULT", 0);
        a = g1eVar;
        b = new g1e[]{g1eVar, new g1e("SIGNED", 1), new g1e("FIXED", 2)};
    }

    public static g1e[] values() {
        return (g1e[]) b.clone();
    }
}
