// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class mr8 implements gr8 {
    public static final ir8 a;
    public static final /* synthetic */ mr8[] b;

    static {
        ir8 ir8Var = new ir8();
        a = ir8Var;
        b = new mr8[]{ir8Var, new mr8() { // from class: jr8
            @Override // gr8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new mr8() { // from class: kr8
            @Override // gr8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new mr8() { // from class: lr8
            @Override // gr8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static mr8 valueOf(String str) {
        return (mr8) Enum.valueOf(mr8.class, str);
    }

    public static mr8[] values() {
        return (mr8[]) b.clone();
    }
}
