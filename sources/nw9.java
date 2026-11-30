// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nw9 {
    public static final nw9 a;
    public static final nw9 b;
    public static final nw9 c;
    public static final /* synthetic */ nw9[] d;

    static {
        nw9 nw9Var = new nw9("NETWORK_UNMETERED", 0);
        a = nw9Var;
        nw9 nw9Var2 = new nw9("DEVICE_IDLE", 1);
        b = nw9Var2;
        nw9 nw9Var3 = new nw9("DEVICE_CHARGING", 2);
        c = nw9Var3;
        d = new nw9[]{nw9Var, nw9Var2, nw9Var3};
    }

    public static nw9 valueOf(String str) {
        return (nw9) Enum.valueOf(nw9.class, str);
    }

    public static nw9[] values() {
        return (nw9[]) d.clone();
    }
}
