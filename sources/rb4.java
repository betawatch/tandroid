// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 rb4, still in use, count: 1, list:
  (r4v1 rb4) from 0x0033: FILLED_NEW_ARRAY (r1v1 rb4), (r0v0 rb4), (r5v1 rb4), (r4v1 rb4) A[WRAPPED] (LINE:52) elemType: rb4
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
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rb4 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final rb4[] e;
    public final byte a;

    static {
        rb4 rb4Var = b;
        rb4 rb4Var2 = c;
        rb4 rb4Var3 = d;
        e = new rb4[]{rb4Var2, rb4Var, rb4Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rb4(int i) {
        this.a = i;
    }

    public static rb4 valueOf(String str) {
        return (rb4) Enum.valueOf(rb4.class, str);
    }

    public static rb4[] values() {
        return (rb4[]) f.clone();
    }
}
