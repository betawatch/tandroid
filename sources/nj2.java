// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nj2 {
    public static final nj2 a;
    public static final /* synthetic */ nj2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    nj2 EF0;

    static {
        nj2 nj2Var = new nj2("UNKNOWN", 0);
        nj2 nj2Var2 = new nj2("ANDROID_FIREBASE", 1);
        a = nj2Var2;
        b = new nj2[]{nj2Var, nj2Var2};
    }

    public static nj2 valueOf(String str) {
        return (nj2) Enum.valueOf(nj2.class, str);
    }

    public static nj2[] values() {
        return (nj2[]) b.clone();
    }
}
