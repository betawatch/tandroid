// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class oz9 {
    public static final oz9 a;
    public static final oz9 b;
    public static final oz9 c;
    public static final /* synthetic */ oz9[] d;

    static {
        oz9 oz9Var = new oz9("NETWORK_UNMETERED", 0);
        a = oz9Var;
        oz9 oz9Var2 = new oz9("DEVICE_IDLE", 1);
        b = oz9Var2;
        oz9 oz9Var3 = new oz9("DEVICE_CHARGING", 2);
        c = oz9Var3;
        d = new oz9[]{oz9Var, oz9Var2, oz9Var3};
    }

    public static oz9 valueOf(String str) {
        return (oz9) Enum.valueOf(oz9.class, str);
    }

    public static oz9[] values() {
        return (oz9[]) d.clone();
    }
}
