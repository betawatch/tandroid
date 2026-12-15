// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 q74, still in use, count: 1, list:
  (r4v1 q74) from 0x0033: FILLED_NEW_ARRAY (r1v1 q74), (r0v0 q74), (r5v1 q74), (r4v1 q74) A[WRAPPED] (LINE:52) elemType: q74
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
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class q74 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final q74[] e;
    public final byte a;

    static {
        q74 q74Var = b;
        q74 q74Var2 = c;
        q74 q74Var3 = d;
        e = new q74[]{q74Var2, q74Var, q74Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q74(int i) {
        this.a = i;
    }

    public static q74 valueOf(String str) {
        return (q74) Enum.valueOf(q74.class, str);
    }

    public static q74[] values() {
        return (q74[]) f.clone();
    }
}
