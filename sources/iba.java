// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class iba {
    public static final iba a;
    public static final iba b;
    public static final iba c;
    public static final /* synthetic */ iba[] d;

    static {
        iba ibaVar = new iba("NETWORK_UNMETERED", 0);
        a = ibaVar;
        iba ibaVar2 = new iba("DEVICE_IDLE", 1);
        b = ibaVar2;
        iba ibaVar3 = new iba("DEVICE_CHARGING", 2);
        c = ibaVar3;
        d = new iba[]{ibaVar, ibaVar2, ibaVar3};
    }

    public static iba valueOf(String str) {
        return (iba) Enum.valueOf(iba.class, str);
    }

    public static iba[] values() {
        return (iba[]) d.clone();
    }
}
