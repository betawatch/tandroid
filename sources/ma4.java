// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 ma4, still in use, count: 1, list:
  (r4v1 ma4) from 0x0033: FILLED_NEW_ARRAY (r1v1 ma4), (r0v0 ma4), (r5v1 ma4), (r4v1 ma4) A[WRAPPED] (LINE:52) elemType: ma4
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ma4 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final ma4[] e;
    public final byte a;

    static {
        ma4 ma4Var = b;
        ma4 ma4Var2 = c;
        ma4 ma4Var3 = d;
        e = new ma4[]{ma4Var2, ma4Var, ma4Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ma4(int i) {
        this.a = i;
    }

    public static ma4 valueOf(String str) {
        return (ma4) Enum.valueOf(ma4.class, str);
    }

    public static ma4[] values() {
        return (ma4[]) f.clone();
    }
}
