// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jw3 {
    public static final jw3 a;
    public static final jw3 b;
    public static final jw3 c;
    public static final /* synthetic */ jw3[] d;

    static {
        jw3 jw3Var = new jw3("NONE", 0);
        a = jw3Var;
        jw3 jw3Var2 = new jw3("VERTICAL", 1);
        b = jw3Var2;
        jw3 jw3Var3 = new jw3("FULL", 2);
        c = jw3Var3;
        d = new jw3[]{jw3Var, jw3Var2, jw3Var3};
    }

    public static jw3 valueOf(String str) {
        return (jw3) Enum.valueOf(jw3.class, str);
    }

    public static jw3[] values() {
        return (jw3[]) d.clone();
    }
}
