// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class r21 {
    public static final r21 a;
    public static final r21 b;
    public static final r21 c;
    public static final /* synthetic */ r21[] d;

    static {
        r21 r21Var = new r21("SUSPEND", 0);
        a = r21Var;
        r21 r21Var2 = new r21("DROP_OLDEST", 1);
        b = r21Var2;
        r21 r21Var3 = new r21("DROP_LATEST", 2);
        c = r21Var3;
        d = new r21[]{r21Var, r21Var2, r21Var3};
    }

    public static r21 valueOf(String str) {
        return (r21) Enum.valueOf(r21.class, str);
    }

    public static r21[] values() {
        return (r21[]) d.clone();
    }
}
