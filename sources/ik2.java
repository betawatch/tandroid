// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ik2 {
    public static final ik2 a;
    public static final /* synthetic */ ik2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ik2 EF0;

    static {
        ik2 ik2Var = new ik2("UNKNOWN", 0);
        ik2 ik2Var2 = new ik2("ANDROID_FIREBASE", 1);
        a = ik2Var2;
        b = new ik2[]{ik2Var, ik2Var2};
    }

    public static ik2 valueOf(String str) {
        return (ik2) Enum.valueOf(ik2.class, str);
    }

    public static ik2[] values() {
        return (ik2[]) b.clone();
    }
}
