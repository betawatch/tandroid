// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class dp8 implements xo8 {
    public static final zo8 a;
    public static final /* synthetic */ dp8[] b;

    static {
        zo8 zo8Var = new zo8();
        a = zo8Var;
        b = new dp8[]{zo8Var, new dp8() { // from class: ap8
            @Override // xo8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new dp8() { // from class: bp8
            @Override // xo8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new dp8() { // from class: cp8
            @Override // xo8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static dp8 valueOf(String str) {
        return (dp8) Enum.valueOf(dp8.class, str);
    }

    public static dp8[] values() {
        return (dp8[]) b.clone();
    }
}
