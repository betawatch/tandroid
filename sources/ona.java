// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ona {
    public static final ona a;
    public static final ona b;
    public static final /* synthetic */ ona[] c;

    static {
        ona onaVar = new ona("GENERAL", 0);
        a = onaVar;
        ona onaVar2 = new ona("FALLBACK", 1);
        b = onaVar2;
        c = new ona[]{onaVar, onaVar2};
    }

    public static ona valueOf(String str) {
        return (ona) Enum.valueOf(ona.class, str);
    }

    public static ona[] values() {
        return (ona[]) c.clone();
    }
}
