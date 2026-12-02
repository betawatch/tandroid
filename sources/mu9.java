// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class mu9 {
    public static final mu9 a;
    public static final mu9 b;
    public static final /* synthetic */ mu9[] c;

    static {
        mu9 mu9Var = new mu9("FRONT", 0);
        a = mu9Var;
        mu9 mu9Var2 = new mu9("BACK", 1);
        b = mu9Var2;
        c = new mu9[]{mu9Var, mu9Var2};
    }

    public static mu9 valueOf(String str) {
        return (mu9) Enum.valueOf(mu9.class, str);
    }

    public static mu9[] values() {
        return (mu9[]) c.clone();
    }
}
