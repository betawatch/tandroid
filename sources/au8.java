// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class au8 implements ut8 {
    public static final wt8 a;
    public static final /* synthetic */ au8[] b;

    static {
        wt8 wt8Var = new wt8();
        a = wt8Var;
        b = new au8[]{wt8Var, new au8() { // from class: xt8
            @Override // ut8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new au8() { // from class: yt8
            @Override // ut8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new au8() { // from class: zt8
            @Override // ut8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static au8 valueOf(String str) {
        return (au8) Enum.valueOf(au8.class, str);
    }

    public static au8[] values() {
        return (au8[]) b.clone();
    }
}
