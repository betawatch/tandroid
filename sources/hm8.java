// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class hm8 implements bm8 {
    public static final dm8 a;
    public static final /* synthetic */ hm8[] b;

    static {
        dm8 dm8Var = new dm8();
        a = dm8Var;
        b = new hm8[]{dm8Var, new hm8() { // from class: em8
            @Override // bm8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new hm8() { // from class: fm8
            @Override // bm8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new hm8() { // from class: gm8
            @Override // bm8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static hm8 valueOf(String str) {
        return (hm8) Enum.valueOf(hm8.class, str);
    }

    public static hm8[] values() {
        return (hm8[]) b.clone();
    }
}
