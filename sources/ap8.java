// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class ap8 implements uo8 {
    public static final wo8 a;
    public static final /* synthetic */ ap8[] b;

    static {
        wo8 wo8Var = new wo8();
        a = wo8Var;
        b = new ap8[]{wo8Var, new ap8() { // from class: xo8
            @Override // uo8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new ap8() { // from class: yo8
            @Override // uo8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new ap8() { // from class: zo8
            @Override // uo8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static ap8 valueOf(String str) {
        return (ap8) Enum.valueOf(ap8.class, str);
    }

    public static ap8[] values() {
        return (ap8[]) b.clone();
    }
}
