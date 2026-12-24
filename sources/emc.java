// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class emc {
    public static final emc a;
    public static final emc b;
    public static final emc c;
    public static final /* synthetic */ emc[] d;

    static {
        emc emcVar = new emc("TOP", 0);
        a = emcVar;
        emc emcVar2 = new emc("LEFT", 1);
        b = emcVar2;
        emc emcVar3 = new emc("BOTTOM", 2);
        c = emcVar3;
        d = new emc[]{emcVar, emcVar2, emcVar3};
    }

    public static emc valueOf(String str) {
        return (emc) Enum.valueOf(emc.class, str);
    }

    public static emc[] values() {
        return (emc[]) d.clone();
    }
}
