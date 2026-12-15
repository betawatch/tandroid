// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class txd {
    public static final txd a;
    public static final /* synthetic */ txd[] b;

    static {
        txd txdVar = new txd("DEFAULT", 0);
        a = txdVar;
        b = new txd[]{txdVar, new txd("SIGNED", 1), new txd("FIXED", 2)};
    }

    public static txd[] values() {
        return (txd[]) b.clone();
    }
}
