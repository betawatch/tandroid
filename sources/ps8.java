// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ps8 implements js8 {
    public static final ls8 a;
    public static final /* synthetic */ ps8[] b;

    static {
        ls8 ls8Var = new ls8();
        a = ls8Var;
        b = new ps8[]{ls8Var, new ps8() { // from class: ms8
            @Override // js8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new ps8() { // from class: ns8
            @Override // js8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new ps8() { // from class: os8
            @Override // js8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static ps8 valueOf(String str) {
        return (ps8) Enum.valueOf(ps8.class, str);
    }

    public static ps8[] values() {
        return (ps8[]) b.clone();
    }
}
