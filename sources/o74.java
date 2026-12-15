// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 o74, still in use, count: 1, list:
  (r4v1 o74) from 0x0033: FILLED_NEW_ARRAY (r1v1 o74), (r0v0 o74), (r5v1 o74), (r4v1 o74) A[WRAPPED] (LINE:52) elemType: o74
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
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class o74 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final o74[] e;
    public final byte a;

    static {
        o74 o74Var = b;
        o74 o74Var2 = c;
        o74 o74Var3 = d;
        e = new o74[]{o74Var2, o74Var, o74Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o74(int i) {
        this.a = i;
    }

    public static o74 valueOf(String str) {
        return (o74) Enum.valueOf(o74.class, str);
    }

    public static o74[] values() {
        return (o74[]) f.clone();
    }
}
