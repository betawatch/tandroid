// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class v39 {
    public static final v39 a;
    public static final v39 b;
    public static final v39 c;
    public static final /* synthetic */ v39[] d;

    static {
        v39 v39Var = new v39("DEFAULT", 0);
        a = v39Var;
        v39 v39Var2 = new v39("VERY_LOW", 1);
        b = v39Var2;
        v39 v39Var3 = new v39("HIGHEST", 2);
        c = v39Var3;
        d = new v39[]{v39Var, v39Var2, v39Var3};
    }

    public static v39 valueOf(String str) {
        return (v39) Enum.valueOf(v39.class, str);
    }

    public static v39[] values() {
        return (v39[]) d.clone();
    }
}
