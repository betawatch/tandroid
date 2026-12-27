// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bba {
    public static final bba a;
    public static final bba b;
    public static final bba c;
    public static final /* synthetic */ bba[] d;

    static {
        bba bbaVar = new bba("NETWORK_UNMETERED", 0);
        a = bbaVar;
        bba bbaVar2 = new bba("DEVICE_IDLE", 1);
        b = bbaVar2;
        bba bbaVar3 = new bba("DEVICE_CHARGING", 2);
        c = bbaVar3;
        d = new bba[]{bbaVar, bbaVar2, bbaVar3};
    }

    public static bba valueOf(String str) {
        return (bba) Enum.valueOf(bba.class, str);
    }

    public static bba[] values() {
        return (bba[]) d.clone();
    }
}
