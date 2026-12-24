// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class k3e {
    public static final k3e a;
    public static final /* synthetic */ k3e[] b;

    static {
        k3e k3eVar = new k3e("DEFAULT", 0);
        a = k3eVar;
        b = new k3e[]{k3eVar, new k3e("SIGNED", 1), new k3e("FIXED", 2)};
    }

    public static k3e[] values() {
        return (k3e[]) b.clone();
    }
}
