// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class un2 {
    public static final un2 a;
    public static final /* synthetic */ un2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    un2 EF0;

    static {
        un2 un2Var = new un2("UNKNOWN", 0);
        un2 un2Var2 = new un2("ANDROID_FIREBASE", 1);
        a = un2Var2;
        b = new un2[]{un2Var, un2Var2};
    }

    public static un2 valueOf(String str) {
        return (un2) Enum.valueOf(un2.class, str);
    }

    public static un2[] values() {
        return (un2[]) b.clone();
    }
}
