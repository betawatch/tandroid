// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fy9 {
    public static final fy9 a;
    public static final fy9 b;
    public static final fy9 c;
    public static final /* synthetic */ fy9[] d;

    static {
        fy9 fy9Var = new fy9("NETWORK_UNMETERED", 0);
        a = fy9Var;
        fy9 fy9Var2 = new fy9("DEVICE_IDLE", 1);
        b = fy9Var2;
        fy9 fy9Var3 = new fy9("DEVICE_CHARGING", 2);
        c = fy9Var3;
        d = new fy9[]{fy9Var, fy9Var2, fy9Var3};
    }

    public static fy9 valueOf(String str) {
        return (fy9) Enum.valueOf(fy9.class, str);
    }

    public static fy9[] values() {
        return (fy9[]) d.clone();
    }
}
