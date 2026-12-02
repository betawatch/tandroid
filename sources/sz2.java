// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class sz2 {
    public static final sz2 a;
    public static final /* synthetic */ sz2[] b;

    static {
        sz2 sz2Var = new sz2("COROUTINE_SUSPENDED", 0);
        a = sz2Var;
        b = new sz2[]{sz2Var, new sz2("UNDECIDED", 1), new sz2("RESUMED", 2)};
    }

    public static sz2 valueOf(String str) {
        return (sz2) Enum.valueOf(sz2.class, str);
    }

    public static sz2[] values() {
        return (sz2[]) b.clone();
    }
}
