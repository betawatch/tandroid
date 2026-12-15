// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class eva {
    public static final eva a;
    public static final eva b;
    public static final /* synthetic */ eva[] c;

    static {
        eva evaVar = new eva("GLASS", 0);
        a = evaVar;
        eva evaVar2 = new eva("ACCENT", 1);
        b = evaVar2;
        c = new eva[]{evaVar, evaVar2};
    }

    public static eva valueOf(String str) {
        return (eva) Enum.valueOf(eva.class, str);
    }

    public static eva[] values() {
        return (eva[]) c.clone();
    }
}
