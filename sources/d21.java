// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class d21 {
    public static final d21 a;
    public static final d21 b;
    public static final d21 c;
    public static final /* synthetic */ d21[] d;

    static {
        d21 d21Var = new d21("SUSPEND", 0);
        a = d21Var;
        d21 d21Var2 = new d21("DROP_OLDEST", 1);
        b = d21Var2;
        d21 d21Var3 = new d21("DROP_LATEST", 2);
        c = d21Var3;
        d = new d21[]{d21Var, d21Var2, d21Var3};
    }

    public static d21 valueOf(String str) {
        return (d21) Enum.valueOf(d21.class, str);
    }

    public static d21[] values() {
        return (d21[]) d.clone();
    }
}
