// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dz9 {
    public static final dz9 a;
    public static final dz9 b;
    public static final dz9 c;
    public static final /* synthetic */ dz9[] d;

    static {
        dz9 dz9Var = new dz9("HIGH", 0);
        a = dz9Var;
        dz9 dz9Var2 = new dz9("MEDIUM", 1);
        b = dz9Var2;
        dz9 dz9Var3 = new dz9("LOW", 2);
        c = dz9Var3;
        d = new dz9[]{dz9Var, dz9Var2, dz9Var3};
    }

    public static dz9 valueOf(String str) {
        return (dz9) Enum.valueOf(dz9.class, str);
    }

    public static dz9[] values() {
        return (dz9[]) d.clone();
    }
}
