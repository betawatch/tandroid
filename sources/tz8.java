// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class tz8 implements nz8 {
    public static final pz8 a;
    public static final /* synthetic */ tz8[] b;

    static {
        pz8 pz8Var = new pz8();
        a = pz8Var;
        b = new tz8[]{pz8Var, new tz8() { // from class: qz8
            @Override // nz8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new tz8() { // from class: rz8
            @Override // nz8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new tz8() { // from class: sz8
            @Override // nz8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static tz8 valueOf(String str) {
        return (tz8) Enum.valueOf(tz8.class, str);
    }

    public static tz8[] values() {
        return (tz8[]) b.clone();
    }
}
