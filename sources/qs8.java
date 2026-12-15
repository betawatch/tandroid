// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class qs8 implements ks8 {
    public static final ms8 a;
    public static final /* synthetic */ qs8[] b;

    static {
        ms8 ms8Var = new ms8();
        a = ms8Var;
        b = new qs8[]{ms8Var, new qs8() { // from class: ns8
            @Override // ks8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new qs8() { // from class: os8
            @Override // ks8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new qs8() { // from class: ps8
            @Override // ks8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static qs8 valueOf(String str) {
        return (qs8) Enum.valueOf(qs8.class, str);
    }

    public static qs8[] values() {
        return (qs8[]) b.clone();
    }
}
