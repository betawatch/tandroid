// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cz9 {
    public static final cz9 a;
    public static final cz9 b;
    public static final /* synthetic */ cz9[] c;

    static {
        cz9 cz9Var = new cz9("FRONT", 0);
        a = cz9Var;
        cz9 cz9Var2 = new cz9("BACK", 1);
        b = cz9Var2;
        c = new cz9[]{cz9Var, cz9Var2};
    }

    public static cz9 valueOf(String str) {
        return (cz9) Enum.valueOf(cz9.class, str);
    }

    public static cz9[] values() {
        return (cz9[]) c.clone();
    }
}
