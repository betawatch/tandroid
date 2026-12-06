// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rv3 {
    public static final rv3 a;
    public static final rv3 b;
    public static final rv3 c;
    public static final /* synthetic */ rv3[] d;

    static {
        rv3 rv3Var = new rv3("NONE", 0);
        a = rv3Var;
        rv3 rv3Var2 = new rv3("VERTICAL", 1);
        b = rv3Var2;
        rv3 rv3Var3 = new rv3("FULL", 2);
        c = rv3Var3;
        d = new rv3[]{rv3Var, rv3Var2, rv3Var3};
    }

    public static rv3 valueOf(String str) {
        return (rv3) Enum.valueOf(rv3.class, str);
    }

    public static rv3[] values() {
        return (rv3[]) d.clone();
    }
}
