// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f04 {
    public static final f04 a;
    public static final f04 b;
    public static final f04 c;
    public static final /* synthetic */ f04[] d;

    static {
        f04 f04Var = new f04("NONE", 0);
        a = f04Var;
        f04 f04Var2 = new f04("VERTICAL", 1);
        b = f04Var2;
        f04 f04Var3 = new f04("FULL", 2);
        c = f04Var3;
        d = new f04[]{f04Var, f04Var2, f04Var3};
    }

    public static f04 valueOf(String str) {
        return (f04) Enum.valueOf(f04.class, str);
    }

    public static f04[] values() {
        return (f04[]) d.clone();
    }
}
