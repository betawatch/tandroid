// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class mo5 {
    public static final mo5 a;
    public static final mo5 b;
    public static final /* synthetic */ mo5[] c;

    static {
        mo5 mo5Var = new mo5("BACK", 0);
        a = mo5Var;
        mo5 mo5Var2 = new mo5("MENU", 1);
        b = mo5Var2;
        c = new mo5[]{mo5Var, mo5Var2};
    }

    public static mo5 valueOf(String str) {
        return (mo5) Enum.valueOf(mo5.class, str);
    }

    public static mo5[] values() {
        return (mo5[]) c.clone();
    }
}
