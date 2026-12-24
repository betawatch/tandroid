// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ee9 {
    public static final ee9 a;
    public static final /* synthetic */ ee9[] b;

    static {
        ee9 ee9Var = new ee9("DEFAULT", 0);
        a = ee9Var;
        b = new ee9[]{ee9Var, new ee9("SIGNED", 1), new ee9("FIXED", 2)};
    }

    public static ee9 valueOf(String str) {
        return (ee9) Enum.valueOf(ee9.class, str);
    }

    public static ee9[] values() {
        return (ee9[]) b.clone();
    }
}
