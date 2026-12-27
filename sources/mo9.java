// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mo9 {
    public static final mo9 a;
    public static final mo9 b;
    public static final /* synthetic */ mo9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    mo9 EF0;

    static {
        mo9 mo9Var = new mo9("FULL_BACKGROUND", 0);
        mo9 mo9Var2 = new mo9("SECTION_COLOR_BACKGROUND", 1);
        mo9 mo9Var3 = new mo9("OPTIMIZED_BACKGROUND", 2);
        a = mo9Var3;
        mo9 mo9Var4 = new mo9("DRAW_VERTICES", 3);
        b = mo9Var4;
        c = new mo9[]{mo9Var, mo9Var2, mo9Var3, mo9Var4};
    }

    public static mo9 valueOf(String str) {
        return (mo9) Enum.valueOf(mo9.class, str);
    }

    public static mo9[] values() {
        return (mo9[]) c.clone();
    }
}
