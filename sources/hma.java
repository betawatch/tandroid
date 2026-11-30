// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hma {
    public static final hma a;
    public static final hma b;
    public static final /* synthetic */ hma[] c;

    static {
        hma hmaVar = new hma("GENERAL", 0);
        a = hmaVar;
        hma hmaVar2 = new hma("FALLBACK", 1);
        b = hmaVar2;
        c = new hma[]{hmaVar, hmaVar2};
    }

    public static hma valueOf(String str) {
        return (hma) Enum.valueOf(hma.class, str);
    }

    public static hma[] values() {
        return (hma[]) c.clone();
    }
}
