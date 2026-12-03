// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class lv3 {
    public static final lv3 a;
    public static final lv3 b;
    public static final lv3 c;
    public static final /* synthetic */ lv3[] d;

    static {
        lv3 lv3Var = new lv3("NONE", 0);
        a = lv3Var;
        lv3 lv3Var2 = new lv3("VERTICAL", 1);
        b = lv3Var2;
        lv3 lv3Var3 = new lv3("FULL", 2);
        c = lv3Var3;
        d = new lv3[]{lv3Var, lv3Var2, lv3Var3};
    }

    public static lv3 valueOf(String str) {
        return (lv3) Enum.valueOf(lv3.class, str);
    }

    public static lv3[] values() {
        return (lv3[]) d.clone();
    }
}
