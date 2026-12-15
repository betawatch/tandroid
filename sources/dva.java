// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dva {
    public static final dva a;
    public static final dva b;
    public static final /* synthetic */ dva[] c;

    static {
        dva dvaVar = new dva("ICON", 0);
        a = dvaVar;
        dva dvaVar2 = new dva("TEXT", 1);
        b = dvaVar2;
        c = new dva[]{dvaVar, dvaVar2};
    }

    public static dva valueOf(String str) {
        return (dva) Enum.valueOf(dva.class, str);
    }

    public static dva[] values() {
        return (dva[]) c.clone();
    }
}
