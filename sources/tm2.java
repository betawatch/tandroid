// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tm2 {
    public static final tm2 a;
    public static final /* synthetic */ tm2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    tm2 EF0;

    static {
        tm2 tm2Var = new tm2("UNKNOWN", 0);
        tm2 tm2Var2 = new tm2("ANDROID_FIREBASE", 1);
        a = tm2Var2;
        b = new tm2[]{tm2Var, tm2Var2};
    }

    public static tm2 valueOf(String str) {
        return (tm2) Enum.valueOf(tm2.class, str);
    }

    public static tm2[] values() {
        return (tm2[]) b.clone();
    }
}
