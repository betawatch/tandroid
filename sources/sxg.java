// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sxg {
    public static final sxg a;
    public static final /* synthetic */ sxg[] b;

    static {
        sxg sxgVar = new sxg("DEFAULT", 0);
        a = sxgVar;
        b = new sxg[]{sxgVar, new sxg("SIGNED", 1), new sxg("FIXED", 2)};
    }

    public static sxg[] values() {
        return (sxg[]) b.clone();
    }
}
