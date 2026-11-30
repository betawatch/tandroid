// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pj2 {
    public static final pj2 a;
    public static final /* synthetic */ pj2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    pj2 EF0;

    static {
        pj2 pj2Var = new pj2("UNKNOWN", 0);
        pj2 pj2Var2 = new pj2("ANDROID_FIREBASE", 1);
        a = pj2Var2;
        b = new pj2[]{pj2Var, pj2Var2};
    }

    public static pj2 valueOf(String str) {
        return (pj2) Enum.valueOf(pj2.class, str);
    }

    public static pj2[] values() {
        return (pj2[]) b.clone();
    }
}
