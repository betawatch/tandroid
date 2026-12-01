// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class lo8 implements fo8 {
    public static final ho8 a;
    public static final /* synthetic */ lo8[] b;

    static {
        ho8 ho8Var = new ho8();
        a = ho8Var;
        b = new lo8[]{ho8Var, new lo8() { // from class: io8
            @Override // fo8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new lo8() { // from class: jo8
            @Override // fo8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new lo8() { // from class: ko8
            @Override // fo8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static lo8 valueOf(String str) {
        return (lo8) Enum.valueOf(lo8.class, str);
    }

    public static lo8[] values() {
        return (lo8[]) b.clone();
    }
}
