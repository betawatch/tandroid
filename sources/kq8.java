// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class kq8 implements eq8 {
    public static final gq8 a;
    public static final /* synthetic */ kq8[] b;

    static {
        gq8 gq8Var = new gq8();
        a = gq8Var;
        b = new kq8[]{gq8Var, new kq8() { // from class: hq8
            @Override // eq8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new kq8() { // from class: iq8
            @Override // eq8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new kq8() { // from class: jq8
            @Override // eq8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static kq8 valueOf(String str) {
        return (kq8) Enum.valueOf(kq8.class, str);
    }

    public static kq8[] values() {
        return (kq8[]) b.clone();
    }
}
