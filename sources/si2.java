// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class si2 {
    public static final si2 a;
    public static final /* synthetic */ si2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    si2 EF0;

    static {
        si2 si2Var = new si2("NONE", 0);
        si2 si2Var2 = new si2("ALL_JSON_OBJECTS", 1);
        si2 si2Var3 = new si2("POLYMORPHIC", 2);
        a = si2Var3;
        b = new si2[]{si2Var, si2Var2, si2Var3};
    }

    public static si2 valueOf(String str) {
        return (si2) Enum.valueOf(si2.class, str);
    }

    public static si2[] values() {
        return (si2[]) b.clone();
    }
}
