// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class dm8 implements xl8 {
    public static final zl8 a;
    public static final /* synthetic */ dm8[] b;

    static {
        zl8 zl8Var = new zl8();
        a = zl8Var;
        b = new dm8[]{zl8Var, new dm8() { // from class: am8
            @Override // xl8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new dm8() { // from class: bm8
            @Override // xl8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new dm8() { // from class: cm8
            @Override // xl8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static dm8 valueOf(String str) {
        return (dm8) Enum.valueOf(dm8.class, str);
    }

    public static dm8[] values() {
        return (dm8[]) b.clone();
    }
}
