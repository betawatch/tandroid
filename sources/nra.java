// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nra {
    public static final nra a;
    public static final nra b;
    public static final /* synthetic */ nra[] c;

    static {
        nra nraVar = new nra("CRASHLYTICS", 0);
        a = nraVar;
        nra nraVar2 = new nra("PERFORMANCE", 1);
        b = nraVar2;
        c = new nra[]{nraVar, nraVar2, new nra("MATT_SAYS_HI", 2)};
    }

    public static nra valueOf(String str) {
        return (nra) Enum.valueOf(nra.class, str);
    }

    public static nra[] values() {
        return (nra[]) c.clone();
    }
}
