// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class rq8 implements lq8 {
    public static final nq8 a;
    public static final /* synthetic */ rq8[] b;

    static {
        nq8 nq8Var = new nq8();
        a = nq8Var;
        b = new rq8[]{nq8Var, new rq8() { // from class: oq8
            @Override // lq8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new rq8() { // from class: pq8
            @Override // lq8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new rq8() { // from class: qq8
            @Override // lq8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static rq8 valueOf(String str) {
        return (rq8) Enum.valueOf(rq8.class, str);
    }

    public static rq8[] values() {
        return (rq8[]) b.clone();
    }
}
