// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ik2 {
    public static final ik2 a;
    public static final /* synthetic */ ik2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ik2 EF0;

    static {
        ik2 ik2Var = new ik2("UNKNOWN", 0);
        ik2 ik2Var2 = new ik2("ANDROID_FIREBASE", 1);
        a = ik2Var2;
        b = new ik2[]{ik2Var, ik2Var2};
    }

    public static ik2 valueOf(String str) {
        return (ik2) Enum.valueOf(ik2.class, str);
    }

    public static ik2[] values() {
        return (ik2[]) b.clone();
    }
}
