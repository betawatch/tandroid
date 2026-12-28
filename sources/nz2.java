// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nz2 {
    public static final nz2 a;
    public static final nz2 b;
    public static final nz2 c;
    public static final nz2 d;
    public static final nz2 e;
    public static final /* synthetic */ nz2[] f;

    static {
        nz2 nz2Var = new nz2("CPU_ACQUIRED", 0);
        a = nz2Var;
        nz2 nz2Var2 = new nz2("BLOCKING", 1);
        b = nz2Var2;
        nz2 nz2Var3 = new nz2("PARKING", 2);
        c = nz2Var3;
        nz2 nz2Var4 = new nz2("DORMANT", 3);
        d = nz2Var4;
        nz2 nz2Var5 = new nz2("TERMINATED", 4);
        e = nz2Var5;
        f = new nz2[]{nz2Var, nz2Var2, nz2Var3, nz2Var4, nz2Var5};
    }

    public static nz2 valueOf(String str) {
        return (nz2) Enum.valueOf(nz2.class, str);
    }

    public static nz2[] values() {
        return (nz2[]) f.clone();
    }
}
