// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 nb4, still in use, count: 1, list:
  (r4v1 nb4) from 0x0033: FILLED_NEW_ARRAY (r1v1 nb4), (r0v0 nb4), (r5v1 nb4), (r4v1 nb4) A[WRAPPED] (LINE:52) elemType: nb4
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
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nb4 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final nb4[] e;
    public final byte a;

    static {
        nb4 nb4Var = b;
        nb4 nb4Var2 = c;
        nb4 nb4Var3 = d;
        e = new nb4[]{nb4Var2, nb4Var, nb4Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public nb4(int i) {
        this.a = i;
    }

    public static nb4 valueOf(String str) {
        return (nb4) Enum.valueOf(nb4.class, str);
    }

    public static nb4[] values() {
        return (nb4[]) f.clone();
    }
}
