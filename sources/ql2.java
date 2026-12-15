// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ql2 {
    public static final ql2 a;
    public static final /* synthetic */ ql2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ql2 EF0;

    static {
        ql2 ql2Var = new ql2("UNKNOWN", 0);
        ql2 ql2Var2 = new ql2("ANDROID_FIREBASE", 1);
        a = ql2Var2;
        b = new ql2[]{ql2Var, ql2Var2};
    }

    public static ql2 valueOf(String str) {
        return (ql2) Enum.valueOf(ql2.class, str);
    }

    public static ql2[] values() {
        return (ql2[]) b.clone();
    }
}
