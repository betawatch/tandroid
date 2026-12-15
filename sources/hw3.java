// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hw3 {
    public static final hw3 a;
    public static final hw3 b;
    public static final hw3 c;
    public static final /* synthetic */ hw3[] d;

    static {
        hw3 hw3Var = new hw3("NONE", 0);
        a = hw3Var;
        hw3 hw3Var2 = new hw3("VERTICAL", 1);
        b = hw3Var2;
        hw3 hw3Var3 = new hw3("FULL", 2);
        c = hw3Var3;
        d = new hw3[]{hw3Var, hw3Var2, hw3Var3};
    }

    public static hw3 valueOf(String str) {
        return (hw3) Enum.valueOf(hw3.class, str);
    }

    public static hw3[] values() {
        return (hw3[]) d.clone();
    }
}
