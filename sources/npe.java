// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class npe {
    public static final npe a;
    public static final npe b;
    public static final npe c;
    public static final /* synthetic */ npe[] d;

    static {
        npe npeVar = new npe("LEFT", 0);
        a = npeVar;
        npe npeVar2 = new npe("CENTER", 1);
        b = npeVar2;
        npe npeVar3 = new npe("RIGHT", 2);
        c = npeVar3;
        d = new npe[]{npeVar, npeVar2, npeVar3};
    }

    public static npe valueOf(String str) {
        return (npe) Enum.valueOf(npe.class, str);
    }

    public static npe[] values() {
        return (npe[]) d.clone();
    }
}
