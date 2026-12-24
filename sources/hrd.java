// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class hrd {
    public static final hrd a;
    public static final /* synthetic */ hrd[] b;

    static {
        hrd hrdVar = new hrd("DEFAULT", 0);
        a = hrdVar;
        b = new hrd[]{hrdVar, new hrd("SIGNED", 1), new hrd("FIXED", 2)};
    }

    public static hrd[] values() {
        return (hrd[]) b.clone();
    }
}
