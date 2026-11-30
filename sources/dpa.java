// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dpa {
    public static final dpa a;
    public static final dpa b;
    public static final /* synthetic */ dpa[] c;

    static {
        dpa dpaVar = new dpa("ICON", 0);
        a = dpaVar;
        dpa dpaVar2 = new dpa("TEXT", 1);
        b = dpaVar2;
        c = new dpa[]{dpaVar, dpaVar2};
    }

    public static dpa valueOf(String str) {
        return (dpa) Enum.valueOf(dpa.class, str);
    }

    public static dpa[] values() {
        return (dpa[]) c.clone();
    }
}
