// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ica {
    public static final ica a;
    public static final ica b;
    public static final ica c;
    public static final /* synthetic */ ica[] d;

    static {
        ica icaVar = new ica("NETWORK_UNMETERED", 0);
        a = icaVar;
        ica icaVar2 = new ica("DEVICE_IDLE", 1);
        b = icaVar2;
        ica icaVar3 = new ica("DEVICE_CHARGING", 2);
        c = icaVar3;
        d = new ica[]{icaVar, icaVar2, icaVar3};
    }

    public static ica valueOf(String str) {
        return (ica) Enum.valueOf(ica.class, str);
    }

    public static ica[] values() {
        return (ica[]) d.clone();
    }
}
