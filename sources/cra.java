// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cra {
    public static final cra a;
    public static final cra b;
    public static final /* synthetic */ cra[] c;

    static {
        cra craVar = new cra("GLASS", 0);
        a = craVar;
        cra craVar2 = new cra("ACCENT", 1);
        b = craVar2;
        c = new cra[]{craVar, craVar2};
    }

    public static cra valueOf(String str) {
        return (cra) Enum.valueOf(cra.class, str);
    }

    public static cra[] values() {
        return (cra[]) c.clone();
    }
}
