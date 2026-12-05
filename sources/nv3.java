// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nv3 {
    public static final nv3 a;
    public static final nv3 b;
    public static final nv3 c;
    public static final /* synthetic */ nv3[] d;

    static {
        nv3 nv3Var = new nv3("NONE", 0);
        a = nv3Var;
        nv3 nv3Var2 = new nv3("VERTICAL", 1);
        b = nv3Var2;
        nv3 nv3Var3 = new nv3("FULL", 2);
        c = nv3Var3;
        d = new nv3[]{nv3Var, nv3Var2, nv3Var3};
    }

    public static nv3 valueOf(String str) {
        return (nv3) Enum.valueOf(nv3.class, str);
    }

    public static nv3[] values() {
        return (nv3[]) d.clone();
    }
}
