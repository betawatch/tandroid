// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gr5 {
    public static final gr5 a;
    public static final gr5 b;
    public static final /* synthetic */ gr5[] c;

    static {
        gr5 gr5Var = new gr5("BACK", 0);
        a = gr5Var;
        gr5 gr5Var2 = new gr5("MENU", 1);
        b = gr5Var2;
        c = new gr5[]{gr5Var, gr5Var2};
    }

    public static gr5 valueOf(String str) {
        return (gr5) Enum.valueOf(gr5.class, str);
    }

    public static gr5[] values() {
        return (gr5[]) c.clone();
    }
}
