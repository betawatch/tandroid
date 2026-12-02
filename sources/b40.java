// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class b40 {
    public static final b40 a;
    public static final b40 b;
    public static final /* synthetic */ b40[] c;

    static {
        b40 b40Var = new b40("DISABLED", 0);
        a = b40Var;
        b40 b40Var2 = new b40("RNNOISE", 1);
        b = b40Var2;
        c = new b40[]{b40Var, b40Var2};
    }

    public static b40 valueOf(String str) {
        return (b40) Enum.valueOf(b40.class, str);
    }

    public static b40[] values() {
        return (b40[]) c.clone();
    }
}
