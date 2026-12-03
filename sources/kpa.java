// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class kpa {
    public static final kpa a;
    public static final kpa b;
    public static final /* synthetic */ kpa[] c;

    static {
        kpa kpaVar = new kpa("GENERAL", 0);
        a = kpaVar;
        kpa kpaVar2 = new kpa("FALLBACK", 1);
        b = kpaVar2;
        c = new kpa[]{kpaVar, kpaVar2};
    }

    public static kpa valueOf(String str) {
        return (kpa) Enum.valueOf(kpa.class, str);
    }

    public static kpa[] values() {
        return (kpa[]) c.clone();
    }
}
