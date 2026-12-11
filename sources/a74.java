// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 a74, still in use, count: 1, list:
  (r4v1 a74) from 0x0033: FILLED_NEW_ARRAY (r1v1 a74), (r0v0 a74), (r5v1 a74), (r4v1 a74) A[WRAPPED] (LINE:52) elemType: a74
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
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a74 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final a74[] e;
    public final byte a;

    static {
        a74 a74Var = b;
        a74 a74Var2 = c;
        a74 a74Var3 = d;
        e = new a74[]{a74Var2, a74Var, a74Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a74(int i) {
        this.a = i;
    }

    public static a74 valueOf(String str) {
        return (a74) Enum.valueOf(a74.class, str);
    }

    public static a74[] values() {
        return (a74[]) f.clone();
    }
}
