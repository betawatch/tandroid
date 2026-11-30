// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class um5 {
    public static final um5 a;
    public static final um5 b;
    public static final /* synthetic */ um5[] c;

    static {
        um5 um5Var = new um5("BACK", 0);
        a = um5Var;
        um5 um5Var2 = new um5("MENU", 1);
        b = um5Var2;
        c = new um5[]{um5Var, um5Var2};
    }

    public static um5 valueOf(String str) {
        return (um5) Enum.valueOf(um5.class, str);
    }

    public static um5[] values() {
        return (um5[]) c.clone();
    }
}
