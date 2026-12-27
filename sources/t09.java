// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class t09 implements n09 {
    public static final p09 a;
    public static final /* synthetic */ t09[] b;

    static {
        p09 p09Var = new p09();
        a = p09Var;
        b = new t09[]{p09Var, new t09() { // from class: q09
            @Override // n09
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new t09() { // from class: r09
            @Override // n09
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new t09() { // from class: s09
            @Override // n09
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static t09 valueOf(String str) {
        return (t09) Enum.valueOf(t09.class, str);
    }

    public static t09[] values() {
        return (t09[]) b.clone();
    }
}
