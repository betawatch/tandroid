// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 t64, still in use, count: 1, list:
  (r4v1 t64) from 0x0033: FILLED_NEW_ARRAY (r1v1 t64), (r0v0 t64), (r5v1 t64), (r4v1 t64) A[WRAPPED] (LINE:52) elemType: t64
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
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class t64 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final t64[] e;
    public final byte a;

    static {
        t64 t64Var = b;
        t64 t64Var2 = c;
        t64 t64Var3 = d;
        e = new t64[]{t64Var2, t64Var, t64Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t64(int i) {
        this.a = i;
    }

    public static t64 valueOf(String str) {
        return (t64) Enum.valueOf(t64.class, str);
    }

    public static t64[] values() {
        return (t64[]) f.clone();
    }
}
