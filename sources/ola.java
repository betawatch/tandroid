// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ola {
    public static final ola a;
    public static final ola b;
    public static final /* synthetic */ ola[] c;

    static {
        ola olaVar = new ola("CRASHLYTICS", 0);
        a = olaVar;
        ola olaVar2 = new ola("PERFORMANCE", 1);
        b = olaVar2;
        c = new ola[]{olaVar, olaVar2, new ola("MATT_SAYS_HI", 2)};
    }

    public static ola valueOf(String str) {
        return (ola) Enum.valueOf(ola.class, str);
    }

    public static ola[] values() {
        return (ola[]) c.clone();
    }
}
