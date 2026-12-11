// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class m49 {
    public static final m49 a;
    public static final /* synthetic */ m49[] b;

    static {
        m49 m49Var = new m49("DEFAULT", 0);
        a = m49Var;
        b = new m49[]{m49Var, new m49("SIGNED", 1), new m49("FIXED", 2)};
    }

    public static m49 valueOf(String str) {
        return (m49) Enum.valueOf(m49.class, str);
    }

    public static m49[] values() {
        return (m49[]) b.clone();
    }
}
