// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class c8e {
    public static final c8e a;
    public static final /* synthetic */ c8e[] b;

    static {
        c8e c8eVar = new c8e("DEFAULT", 0);
        a = c8eVar;
        b = new c8e[]{c8eVar, new c8e("SIGNED", 1), new c8e("FIXED", 2)};
    }

    public static c8e[] values() {
        return (c8e[]) b.clone();
    }
}
