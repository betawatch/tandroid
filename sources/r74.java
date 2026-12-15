// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 r74, still in use, count: 1, list:
  (r4v1 r74) from 0x0033: FILLED_NEW_ARRAY (r1v1 r74), (r0v0 r74), (r5v1 r74), (r4v1 r74) A[WRAPPED] (LINE:52) elemType: r74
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
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class r74 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final r74[] e;
    public final byte a;

    static {
        r74 r74Var = b;
        r74 r74Var2 = c;
        r74 r74Var3 = d;
        e = new r74[]{r74Var2, r74Var, r74Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r74(int i) {
        this.a = i;
    }

    public static r74 valueOf(String str) {
        return (r74) Enum.valueOf(r74.class, str);
    }

    public static r74[] values() {
        return (r74[]) f.clone();
    }
}
