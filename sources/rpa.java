// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rpa {
    public static final rpa a;
    public static final rpa b;
    public static final /* synthetic */ rpa[] c;

    static {
        rpa rpaVar = new rpa("DEFAULT", 0);
        a = rpaVar;
        rpa rpaVar2 = new rpa("RECORDING", 1);
        b = rpaVar2;
        c = new rpa[]{rpaVar, rpaVar2};
    }

    public static rpa valueOf(String str) {
        return (rpa) Enum.valueOf(rpa.class, str);
    }

    public static rpa[] values() {
        return (rpa[]) c.clone();
    }
}
