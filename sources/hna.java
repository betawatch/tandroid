// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hna {
    public static final hna a;
    public static final hna b;
    public static final /* synthetic */ hna[] c;

    static {
        hna hnaVar = new hna("DEFAULT", 0);
        a = hnaVar;
        hna hnaVar2 = new hna("RECORDING", 1);
        b = hnaVar2;
        c = new hna[]{hnaVar, hnaVar2};
    }

    public static hna valueOf(String str) {
        return (hna) Enum.valueOf(hna.class, str);
    }

    public static hna[] values() {
        return (hna[]) c.clone();
    }
}
