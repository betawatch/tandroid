// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class m96 {
    public static final m96 a;
    public static final m96 b;
    public static final m96 c;
    public static final m96 d;
    public static final m96 e;
    public static final /* synthetic */ m96[] f;

    static {
        m96 m96Var = new m96("DESTROYED", 0);
        a = m96Var;
        m96 m96Var2 = new m96("INITIALIZED", 1);
        b = m96Var2;
        m96 m96Var3 = new m96("CREATED", 2);
        c = m96Var3;
        m96 m96Var4 = new m96("STARTED", 3);
        d = m96Var4;
        m96 m96Var5 = new m96("RESUMED", 4);
        e = m96Var5;
        f = new m96[]{m96Var, m96Var2, m96Var3, m96Var4, m96Var5};
    }

    public static m96 valueOf(String str) {
        return (m96) Enum.valueOf(m96.class, str);
    }

    public static m96[] values() {
        return (m96[]) f.clone();
    }
}
