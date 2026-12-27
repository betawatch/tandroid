// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class on2 {
    public static final on2 a;
    public static final /* synthetic */ on2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    on2 EF0;

    static {
        on2 on2Var = new on2("UNKNOWN", 0);
        on2 on2Var2 = new on2("ANDROID_FIREBASE", 1);
        a = on2Var2;
        b = new on2[]{on2Var, on2Var2};
    }

    public static on2 valueOf(String str) {
        return (on2) Enum.valueOf(on2.class, str);
    }

    public static on2[] values() {
        return (on2[]) b.clone();
    }
}
