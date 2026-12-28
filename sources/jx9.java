// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jx9 {
    public static final jx9 a;
    public static final jx9 b;
    public static final jx9 c;
    public static final /* synthetic */ jx9[] d;

    static {
        jx9 jx9Var = new jx9("HIGH", 0);
        a = jx9Var;
        jx9 jx9Var2 = new jx9("MEDIUM", 1);
        b = jx9Var2;
        jx9 jx9Var3 = new jx9("LOW", 2);
        c = jx9Var3;
        d = new jx9[]{jx9Var, jx9Var2, jx9Var3};
    }

    public static jx9 valueOf(String str) {
        return (jx9) Enum.valueOf(jx9.class, str);
    }

    public static jx9[] values() {
        return (jx9[]) d.clone();
    }
}
