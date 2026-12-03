// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class iqa {
    public static final iqa a;
    public static final iqa b;
    public static final /* synthetic */ iqa[] c;

    static {
        iqa iqaVar = new iqa("DEFAULT", 0);
        a = iqaVar;
        iqa iqaVar2 = new iqa("RECORDING", 1);
        b = iqaVar2;
        c = new iqa[]{iqaVar, iqaVar2};
    }

    public static iqa valueOf(String str) {
        return (iqa) Enum.valueOf(iqa.class, str);
    }

    public static iqa[] values() {
        return (iqa[]) c.clone();
    }
}
