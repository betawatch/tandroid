// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jv3 {
    public static final jv3 a;
    public static final jv3 b;
    public static final jv3 c;
    public static final /* synthetic */ jv3[] d;

    static {
        jv3 jv3Var = new jv3("NONE", 0);
        a = jv3Var;
        jv3 jv3Var2 = new jv3("VERTICAL", 1);
        b = jv3Var2;
        jv3 jv3Var3 = new jv3("FULL", 2);
        c = jv3Var3;
        d = new jv3[]{jv3Var, jv3Var2, jv3Var3};
    }

    public static jv3 valueOf(String str) {
        return (jv3) Enum.valueOf(jv3.class, str);
    }

    public static jv3[] values() {
        return (jv3[]) d.clone();
    }
}
