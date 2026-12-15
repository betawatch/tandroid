// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pja {
    public static final pja a;
    public static final pja b;
    public static final /* synthetic */ pja[] c;

    static {
        pja pjaVar = new pja("CRASHLYTICS", 0);
        a = pjaVar;
        pja pjaVar2 = new pja("PERFORMANCE", 1);
        b = pjaVar2;
        c = new pja[]{pjaVar, pjaVar2, new pja("MATT_SAYS_HI", 2)};
    }

    public static pja valueOf(String str) {
        return (pja) Enum.valueOf(pja.class, str);
    }

    public static pja[] values() {
        return (pja[]) c.clone();
    }
}
