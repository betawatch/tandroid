// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gta {
    public static final gta a;
    public static final gta b;
    public static final /* synthetic */ gta[] c;

    static {
        gta gtaVar = new gta("GENERAL", 0);
        a = gtaVar;
        gta gtaVar2 = new gta("FALLBACK", 1);
        b = gtaVar2;
        c = new gta[]{gtaVar, gtaVar2};
    }

    public static gta valueOf(String str) {
        return (gta) Enum.valueOf(gta.class, str);
    }

    public static gta[] values() {
        return (gta[]) c.clone();
    }
}
