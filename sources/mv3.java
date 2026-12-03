// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class mv3 {
    public static final mv3 a;
    public static final mv3 b;
    public static final mv3 c;
    public static final /* synthetic */ mv3[] d;

    static {
        mv3 mv3Var = new mv3("NONE", 0);
        a = mv3Var;
        mv3 mv3Var2 = new mv3("VERTICAL", 1);
        b = mv3Var2;
        mv3 mv3Var3 = new mv3("FULL", 2);
        c = mv3Var3;
        d = new mv3[]{mv3Var, mv3Var2, mv3Var3};
    }

    public static mv3 valueOf(String str) {
        return (mv3) Enum.valueOf(mv3.class, str);
    }

    public static mv3[] values() {
        return (mv3[]) d.clone();
    }
}
