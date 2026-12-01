// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class uoa {
    public static final uoa a;
    public static final uoa b;
    public static final /* synthetic */ uoa[] c;

    static {
        uoa uoaVar = new uoa("GENERAL", 0);
        a = uoaVar;
        uoa uoaVar2 = new uoa("FALLBACK", 1);
        b = uoaVar2;
        c = new uoa[]{uoaVar, uoaVar2};
    }

    public static uoa valueOf(String str) {
        return (uoa) Enum.valueOf(uoa.class, str);
    }

    public static uoa[] values() {
        return (uoa[]) c.clone();
    }
}
