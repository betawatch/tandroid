// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class aca {
    public static final aca a;
    public static final aca b;
    public static final aca c;
    public static final /* synthetic */ aca[] d;

    static {
        aca acaVar = new aca("NETWORK_UNMETERED", 0);
        a = acaVar;
        aca acaVar2 = new aca("DEVICE_IDLE", 1);
        b = acaVar2;
        aca acaVar3 = new aca("DEVICE_CHARGING", 2);
        c = acaVar3;
        d = new aca[]{acaVar, acaVar2, acaVar3};
    }

    public static aca valueOf(String str) {
        return (aca) Enum.valueOf(aca.class, str);
    }

    public static aca[] values() {
        return (aca[]) d.clone();
    }
}
