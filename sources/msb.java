// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class msb {
    public static final msb a;
    public static final msb b;
    public static final msb c;
    public static final /* synthetic */ msb[] d;

    static {
        msb msbVar = new msb("LEFT", 0);
        a = msbVar;
        msb msbVar2 = new msb("CENTER", 1);
        b = msbVar2;
        msb msbVar3 = new msb("RIGHT", 2);
        c = msbVar3;
        d = new msb[]{msbVar, msbVar2, msbVar3};
    }

    public static msb valueOf(String str) {
        return (msb) Enum.valueOf(msb.class, str);
    }

    public static msb[] values() {
        return (msb[]) d.clone();
    }
}
