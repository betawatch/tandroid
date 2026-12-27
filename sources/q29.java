// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q29 {
    public static final q29 a;
    public static final q29 b;
    public static final q29 c;
    public static final /* synthetic */ q29[] d;

    static {
        q29 q29Var = new q29("DEFAULT", 0);
        a = q29Var;
        q29 q29Var2 = new q29("VERY_LOW", 1);
        b = q29Var2;
        q29 q29Var3 = new q29("HIGHEST", 2);
        c = q29Var3;
        d = new q29[]{q29Var, q29Var2, q29Var3};
    }

    public static q29 valueOf(String str) {
        return (q29) Enum.valueOf(q29.class, str);
    }

    public static q29[] values() {
        return (q29[]) d.clone();
    }
}
