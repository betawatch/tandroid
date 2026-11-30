// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sy8 {
    public static final sy8 a;
    public static final /* synthetic */ sy8[] b;

    static {
        sy8 sy8Var = new sy8("DEFAULT", 0);
        a = sy8Var;
        b = new sy8[]{sy8Var, new sy8("SIGNED", 1), new sy8("FIXED", 2)};
    }

    public static sy8 valueOf(String str) {
        return (sy8) Enum.valueOf(sy8.class, str);
    }

    public static sy8[] values() {
        return (sy8[]) b.clone();
    }
}
