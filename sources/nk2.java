// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nk2 {
    public static final nk2 a;
    public static final /* synthetic */ nk2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    nk2 EF0;

    static {
        nk2 nk2Var = new nk2("UNKNOWN", 0);
        nk2 nk2Var2 = new nk2("ANDROID_FIREBASE", 1);
        a = nk2Var2;
        b = new nk2[]{nk2Var, nk2Var2};
    }

    public static nk2 valueOf(String str) {
        return (nk2) Enum.valueOf(nk2.class, str);
    }

    public static nk2[] values() {
        return (nk2[]) b.clone();
    }
}
