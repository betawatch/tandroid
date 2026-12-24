// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class v23 {
    public static final v23 a;
    public static final v23 b;
    public static final /* synthetic */ v23[] c;

    static {
        v23 v23Var = new v23("DEFAULT", 0);
        a = v23Var;
        v23 v23Var2 = new v23("LAZY", 1);
        v23 v23Var3 = new v23("ATOMIC", 2);
        b = v23Var3;
        c = new v23[]{v23Var, v23Var2, v23Var3, new v23("UNDISPATCHED", 3)};
    }

    public static v23 valueOf(String str) {
        return (v23) Enum.valueOf(v23.class, str);
    }

    public static v23[] values() {
        return (v23[]) c.clone();
    }
}
