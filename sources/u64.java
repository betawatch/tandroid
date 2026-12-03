// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 u64, still in use, count: 1, list:
  (r4v1 u64) from 0x0033: FILLED_NEW_ARRAY (r1v1 u64), (r0v0 u64), (r5v1 u64), (r4v1 u64) A[WRAPPED] (LINE:52) elemType: u64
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
/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class u64 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final u64[] e;
    public final byte a;

    static {
        u64 u64Var = b;
        u64 u64Var2 = c;
        u64 u64Var3 = d;
        e = new u64[]{u64Var2, u64Var, u64Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u64(int i) {
        this.a = i;
    }

    public static u64 valueOf(String str) {
        return (u64) Enum.valueOf(u64.class, str);
    }

    public static u64[] values() {
        return (u64[]) f.clone();
    }
}
