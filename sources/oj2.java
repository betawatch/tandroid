// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class oj2 {
    public static final oj2 a;
    public static final /* synthetic */ oj2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    oj2 EF0;

    static {
        oj2 oj2Var = new oj2("UNKNOWN", 0);
        oj2 oj2Var2 = new oj2("ANDROID_FIREBASE", 1);
        a = oj2Var2;
        b = new oj2[]{oj2Var, oj2Var2};
    }

    public static oj2 valueOf(String str) {
        return (oj2) Enum.valueOf(oj2.class, str);
    }

    public static oj2[] values() {
        return (oj2[]) b.clone();
    }
}
