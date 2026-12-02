// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class qz9 {
    public static final qz9 a;
    public static final qz9 b;
    public static final /* synthetic */ qz9[] c;

    static {
        qz9 qz9Var = new qz9("LINE", 0);
        a = qz9Var;
        qz9 qz9Var2 = new qz9("TAB", 1);
        b = qz9Var2;
        c = new qz9[]{qz9Var, qz9Var2};
    }

    public static qz9 valueOf(String str) {
        return (qz9) Enum.valueOf(qz9.class, str);
    }

    public static qz9[] values() {
        return (qz9[]) c.clone();
    }
}
