// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 g44, still in use, count: 1, list:
  (r4v1 g44) from 0x0033: FILLED_NEW_ARRAY (r1v1 g44), (r0v0 g44), (r5v1 g44), (r4v1 g44) A[WRAPPED] (LINE:52) elemType: g44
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
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g44 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final g44[] e;
    public final byte a;

    static {
        g44 g44Var = b;
        g44 g44Var2 = c;
        g44 g44Var3 = d;
        e = new g44[]{g44Var2, g44Var, g44Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g44(int i) {
        this.a = i;
    }

    public static g44 valueOf(String str) {
        return (g44) Enum.valueOf(g44.class, str);
    }

    public static g44[] values() {
        return (g44[]) f.clone();
    }
}
