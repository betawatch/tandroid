// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class mo8 implements go8 {
    public static final io8 a;
    public static final /* synthetic */ mo8[] b;

    static {
        io8 io8Var = new io8();
        a = io8Var;
        b = new mo8[]{io8Var, new mo8() { // from class: jo8
            @Override // go8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new mo8() { // from class: ko8
            @Override // go8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new mo8() { // from class: lo8
            @Override // go8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static mo8 valueOf(String str) {
        return (mo8) Enum.valueOf(mo8.class, str);
    }

    public static mo8[] values() {
        return (mo8[]) b.clone();
    }
}
