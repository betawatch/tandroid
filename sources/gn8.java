// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class gn8 implements an8 {
    public static final cn8 a;
    public static final /* synthetic */ gn8[] b;

    static {
        cn8 cn8Var = new cn8();
        a = cn8Var;
        b = new gn8[]{cn8Var, new gn8() { // from class: dn8
            @Override // an8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new gn8() { // from class: en8
            @Override // an8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new gn8() { // from class: fn8
            @Override // an8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static gn8 valueOf(String str) {
        return (gn8) Enum.valueOf(gn8.class, str);
    }

    public static gn8[] values() {
        return (gn8[]) b.clone();
    }
}
