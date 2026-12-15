// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pbc {
    public static final pbc a;
    public static final pbc b;
    public static final pbc c;
    public static final /* synthetic */ pbc[] d;

    static {
        pbc pbcVar = new pbc("TOP", 0);
        a = pbcVar;
        pbc pbcVar2 = new pbc("LEFT", 1);
        b = pbcVar2;
        pbc pbcVar3 = new pbc("BOTTOM", 2);
        c = pbcVar3;
        d = new pbc[]{pbcVar, pbcVar2, pbcVar3};
    }

    public static pbc valueOf(String str) {
        return (pbc) Enum.valueOf(pbc.class, str);
    }

    public static pbc[] values() {
        return (pbc[]) d.clone();
    }
}
