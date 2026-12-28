// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class is8 implements cs8 {
    public static final es8 a;
    public static final /* synthetic */ is8[] b;

    static {
        es8 es8Var = new es8();
        a = es8Var;
        b = new is8[]{es8Var, new is8() { // from class: fs8
            @Override // cs8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new is8() { // from class: gs8
            @Override // cs8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new is8() { // from class: hs8
            @Override // cs8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static is8 valueOf(String str) {
        return (is8) Enum.valueOf(is8.class, str);
    }

    public static is8[] values() {
        return (is8[]) b.clone();
    }
}
