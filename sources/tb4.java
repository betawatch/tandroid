// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 tb4, still in use, count: 1, list:
  (r4v1 tb4) from 0x0033: FILLED_NEW_ARRAY (r1v1 tb4), (r0v0 tb4), (r5v1 tb4), (r4v1 tb4) A[WRAPPED] (LINE:52) elemType: tb4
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
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tb4 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final tb4[] e;
    public final byte a;

    static {
        tb4 tb4Var = b;
        tb4 tb4Var2 = c;
        tb4 tb4Var3 = d;
        e = new tb4[]{tb4Var2, tb4Var, tb4Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tb4(int i) {
        this.a = i;
    }

    public static tb4 valueOf(String str) {
        return (tb4) Enum.valueOf(tb4.class, str);
    }

    public static tb4[] values() {
        return (tb4[]) f.clone();
    }
}
