// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ay9 {
    public static final ay9 a;
    public static final ay9 b;
    public static final ay9 c;
    public static final /* synthetic */ ay9[] d;

    static {
        ay9 ay9Var = new ay9("HIGH", 0);
        a = ay9Var;
        ay9 ay9Var2 = new ay9("MEDIUM", 1);
        b = ay9Var2;
        ay9 ay9Var3 = new ay9("LOW", 2);
        c = ay9Var3;
        d = new ay9[]{ay9Var, ay9Var2, ay9Var3};
    }

    public static ay9 valueOf(String str) {
        return (ay9) Enum.valueOf(ay9.class, str);
    }

    public static ay9[] values() {
        return (ay9[]) d.clone();
    }
}
