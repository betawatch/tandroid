// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class ms8 implements gs8 {
    public static final is8 a;
    public static final /* synthetic */ ms8[] b;

    static {
        is8 is8Var = new is8();
        a = is8Var;
        b = new ms8[]{is8Var, new ms8() { // from class: js8
            @Override // gs8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new ms8() { // from class: ks8
            @Override // gs8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new ms8() { // from class: ls8
            @Override // gs8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static ms8 valueOf(String str) {
        return (ms8) Enum.valueOf(ms8.class, str);
    }

    public static ms8[] values() {
        return (ms8[]) b.clone();
    }
}
