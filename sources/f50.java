// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class f50 {
    public static final f50 a;
    public static final f50 b;
    public static final /* synthetic */ f50[] c;

    static {
        f50 f50Var = new f50("DISABLED", 0);
        a = f50Var;
        f50 f50Var2 = new f50("RNNOISE", 1);
        b = f50Var2;
        c = new f50[]{f50Var, f50Var2};
    }

    public static f50 valueOf(String str) {
        return (f50) Enum.valueOf(f50.class, str);
    }

    public static f50[] values() {
        return (f50[]) c.clone();
    }
}
