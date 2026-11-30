// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class epa {
    public static final epa a;
    public static final epa b;
    public static final /* synthetic */ epa[] c;

    static {
        epa epaVar = new epa("GLASS", 0);
        a = epaVar;
        epa epaVar2 = new epa("ACCENT", 1);
        b = epaVar2;
        c = new epa[]{epaVar, epaVar2};
    }

    public static epa valueOf(String str) {
        return (epa) Enum.valueOf(epa.class, str);
    }

    public static epa[] values() {
        return (epa[]) c.clone();
    }
}
