// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qw9 {
    public static final qw9 a;
    public static final qw9 b;
    public static final qw9 c;
    public static final /* synthetic */ qw9[] d;

    static {
        qw9 qw9Var = new qw9("HIGH", 0);
        a = qw9Var;
        qw9 qw9Var2 = new qw9("MEDIUM", 1);
        b = qw9Var2;
        qw9 qw9Var3 = new qw9("LOW", 2);
        c = qw9Var3;
        d = new qw9[]{qw9Var, qw9Var2, qw9Var3};
    }

    public static qw9 valueOf(String str) {
        return (qw9) Enum.valueOf(qw9.class, str);
    }

    public static qw9[] values() {
        return (qw9[]) d.clone();
    }
}
