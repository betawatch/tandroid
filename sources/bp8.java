// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class bp8 implements vo8 {
    public static final xo8 a;
    public static final /* synthetic */ bp8[] b;

    static {
        xo8 xo8Var = new xo8();
        a = xo8Var;
        b = new bp8[]{xo8Var, new bp8() { // from class: yo8
            @Override // vo8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new bp8() { // from class: zo8
            @Override // vo8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new bp8() { // from class: ap8
            @Override // vo8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static bp8 valueOf(String str) {
        return (bp8) Enum.valueOf(bp8.class, str);
    }

    public static bp8[] values() {
        return (bp8[]) b.clone();
    }
}
