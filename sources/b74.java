// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 b74, still in use, count: 1, list:
  (r4v1 b74) from 0x0033: FILLED_NEW_ARRAY (r1v1 b74), (r0v0 b74), (r5v1 b74), (r4v1 b74) A[WRAPPED] (LINE:52) elemType: b74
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
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class b74 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final b74[] e;
    public final byte a;

    static {
        b74 b74Var = b;
        b74 b74Var2 = c;
        b74 b74Var3 = d;
        e = new b74[]{b74Var2, b74Var, b74Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b74(int i) {
        this.a = i;
    }

    public static b74 valueOf(String str) {
        return (b74) Enum.valueOf(b74.class, str);
    }

    public static b74[] values() {
        return (b74[]) f.clone();
    }
}
