// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nz9 {
    public static final nz9 a;
    public static final nz9 b;
    public static final nz9 c;
    public static final /* synthetic */ nz9[] d;

    static {
        nz9 nz9Var = new nz9("NETWORK_UNMETERED", 0);
        a = nz9Var;
        nz9 nz9Var2 = new nz9("DEVICE_IDLE", 1);
        b = nz9Var2;
        nz9 nz9Var3 = new nz9("DEVICE_CHARGING", 2);
        c = nz9Var3;
        d = new nz9[]{nz9Var, nz9Var2, nz9Var3};
    }

    public static nz9 valueOf(String str) {
        return (nz9) Enum.valueOf(nz9.class, str);
    }

    public static nz9[] values() {
        return (nz9[]) d.clone();
    }
}
