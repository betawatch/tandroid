// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class jz8 implements dz8 {
    public static final fz8 a;
    public static final /* synthetic */ jz8[] b;

    static {
        fz8 fz8Var = new fz8();
        a = fz8Var;
        b = new jz8[]{fz8Var, new jz8() { // from class: gz8
            @Override // dz8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new jz8() { // from class: hz8
            @Override // dz8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new jz8() { // from class: iz8
            @Override // dz8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static jz8 valueOf(String str) {
        return (jz8) Enum.valueOf(jz8.class, str);
    }

    public static jz8[] values() {
        return (jz8[]) b.clone();
    }
}
