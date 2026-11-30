// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 d54, still in use, count: 1, list:
  (r4v1 d54) from 0x0033: FILLED_NEW_ARRAY (r1v1 d54), (r0v0 d54), (r5v1 d54), (r4v1 d54) A[WRAPPED] (LINE:52) elemType: d54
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
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class d54 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final d54[] e;
    public final byte a;

    static {
        d54 d54Var = b;
        d54 d54Var2 = c;
        d54 d54Var3 = d;
        e = new d54[]{d54Var2, d54Var, d54Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d54(int i) {
        this.a = i;
    }

    public static d54 valueOf(String str) {
        return (d54) Enum.valueOf(d54.class, str);
    }

    public static d54[] values() {
        return (d54[]) f.clone();
    }
}
