// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class roa {
    public static final roa a;
    public static final roa b;
    public static final /* synthetic */ roa[] c;

    static {
        roa roaVar = new roa("GLASS", 0);
        a = roaVar;
        roa roaVar2 = new roa("ACCENT", 1);
        b = roaVar2;
        c = new roa[]{roaVar, roaVar2};
    }

    public static roa valueOf(String str) {
        return (roa) Enum.valueOf(roa.class, str);
    }

    public static roa[] values() {
        return (roa[]) c.clone();
    }
}
