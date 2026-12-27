// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 mb4, still in use, count: 1, list:
  (r4v1 mb4) from 0x0033: FILLED_NEW_ARRAY (r1v1 mb4), (r0v0 mb4), (r5v1 mb4), (r4v1 mb4) A[WRAPPED] (LINE:52) elemType: mb4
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
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mb4 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final mb4[] e;
    public final byte a;

    static {
        mb4 mb4Var = b;
        mb4 mb4Var2 = c;
        mb4 mb4Var3 = d;
        e = new mb4[]{mb4Var2, mb4Var, mb4Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public mb4(int i) {
        this.a = i;
    }

    public static mb4 valueOf(String str) {
        return (mb4) Enum.valueOf(mb4.class, str);
    }

    public static mb4[] values() {
        return (mb4[]) f.clone();
    }
}
