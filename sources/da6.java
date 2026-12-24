// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class da6 {
    public static final da6 a;
    public static final da6 b;
    public static final da6 c;
    public static final da6 d;
    public static final da6 e;
    public static final /* synthetic */ da6[] f;

    static {
        da6 da6Var = new da6("DESTROYED", 0);
        a = da6Var;
        da6 da6Var2 = new da6("INITIALIZED", 1);
        b = da6Var2;
        da6 da6Var3 = new da6("CREATED", 2);
        c = da6Var3;
        da6 da6Var4 = new da6("STARTED", 3);
        d = da6Var4;
        da6 da6Var5 = new da6("RESUMED", 4);
        e = da6Var5;
        f = new da6[]{da6Var, da6Var2, da6Var3, da6Var4, da6Var5};
    }

    public static da6 valueOf(String str) {
        return (da6) Enum.valueOf(da6.class, str);
    }

    public static da6[] values() {
        return (da6[]) f.clone();
    }
}
