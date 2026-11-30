// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 a54, still in use, count: 1, list:
  (r4v1 a54) from 0x0033: FILLED_NEW_ARRAY (r1v1 a54), (r0v0 a54), (r5v1 a54), (r4v1 a54) A[WRAPPED] (LINE:52) elemType: a54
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
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class a54 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final a54[] e;
    public final byte a;

    static {
        a54 a54Var = b;
        a54 a54Var2 = c;
        a54 a54Var3 = d;
        e = new a54[]{a54Var2, a54Var, a54Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a54(int i) {
        this.a = i;
    }

    public static a54 valueOf(String str) {
        return (a54) Enum.valueOf(a54.class, str);
    }

    public static a54[] values() {
        return (a54[]) f.clone();
    }
}
