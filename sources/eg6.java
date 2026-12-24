// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class eg6 {
    public static final eg6 a;
    public static final eg6 b;
    public static final eg6 c;
    public static final eg6 d;
    public static final eg6 e;
    public static final /* synthetic */ eg6[] f;

    static {
        eg6 eg6Var = new eg6("DESTROYED", 0);
        a = eg6Var;
        eg6 eg6Var2 = new eg6("INITIALIZED", 1);
        b = eg6Var2;
        eg6 eg6Var3 = new eg6("CREATED", 2);
        c = eg6Var3;
        eg6 eg6Var4 = new eg6("STARTED", 3);
        d = eg6Var4;
        eg6 eg6Var5 = new eg6("RESUMED", 4);
        e = eg6Var5;
        f = new eg6[]{eg6Var, eg6Var2, eg6Var3, eg6Var4, eg6Var5};
    }

    public static eg6 valueOf(String str) {
        return (eg6) Enum.valueOf(eg6.class, str);
    }

    public static eg6[] values() {
        return (eg6[]) f.clone();
    }
}
