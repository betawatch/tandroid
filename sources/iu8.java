// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class iu8 implements cu8 {
    public static final eu8 a;
    public static final /* synthetic */ iu8[] b;

    static {
        eu8 eu8Var = new eu8();
        a = eu8Var;
        b = new iu8[]{eu8Var, new iu8() { // from class: fu8
            @Override // cu8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new iu8() { // from class: gu8
            @Override // cu8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new iu8() { // from class: hu8
            @Override // cu8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static iu8 valueOf(String str) {
        return (iu8) Enum.valueOf(iu8.class, str);
    }

    public static iu8[] values() {
        return (iu8[]) b.clone();
    }
}
