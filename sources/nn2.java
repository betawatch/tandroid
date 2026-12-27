// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nn2 {
    public static final nn2 a;
    public static final /* synthetic */ nn2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    nn2 EF0;

    static {
        nn2 nn2Var = new nn2("UNKNOWN", 0);
        nn2 nn2Var2 = new nn2("ANDROID_FIREBASE", 1);
        a = nn2Var2;
        b = new nn2[]{nn2Var, nn2Var2};
    }

    public static nn2 valueOf(String str) {
        return (nn2) Enum.valueOf(nn2.class, str);
    }

    public static nn2[] values() {
        return (nn2[]) b.clone();
    }
}
