// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class m39 {
    public static final m39 a;
    public static final /* synthetic */ m39[] b;

    static {
        m39 m39Var = new m39("DEFAULT", 0);
        a = m39Var;
        b = new m39[]{m39Var, new m39("SIGNED", 1), new m39("FIXED", 2)};
    }

    public static m39 valueOf(String str) {
        return (m39) Enum.valueOf(m39.class, str);
    }

    public static m39[] values() {
        return (m39[]) b.clone();
    }
}
