// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tmd {
    public static final tmd a;
    public static final /* synthetic */ tmd[] b;

    static {
        tmd tmdVar = new tmd("DEFAULT", 0);
        a = tmdVar;
        b = new tmd[]{tmdVar, new tmd("SIGNED", 1), new tmd("FIXED", 2)};
    }

    public static tmd[] values() {
        return (tmd[]) b.clone();
    }
}
