// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ulg {
    public static final ulg a;
    public static final /* synthetic */ ulg[] b;

    static {
        ulg ulgVar = new ulg("DEFAULT", 0);
        a = ulgVar;
        b = new ulg[]{ulgVar, new ulg("SIGNED", 1), new ulg("FIXED", 2)};
    }

    public static ulg[] values() {
        return (ulg[]) b.clone();
    }
}
