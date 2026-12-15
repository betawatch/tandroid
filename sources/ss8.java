// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class ss8 implements ms8 {
    public static final os8 a;
    public static final /* synthetic */ ss8[] b;

    static {
        os8 os8Var = new os8();
        a = os8Var;
        b = new ss8[]{os8Var, new ss8() { // from class: ps8
            @Override // ms8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new ss8() { // from class: qs8
            @Override // ms8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new ss8() { // from class: rs8
            @Override // ms8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static ss8 valueOf(String str) {
        return (ss8) Enum.valueOf(ss8.class, str);
    }

    public static ss8[] values() {
        return (ss8[]) b.clone();
    }
}
