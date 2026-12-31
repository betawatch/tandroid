// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dy2 {
    public static final dy2 a;
    public static final /* synthetic */ dy2[] b;

    static {
        dy2 dy2Var = new dy2("COROUTINE_SUSPENDED", 0);
        a = dy2Var;
        b = new dy2[]{dy2Var, new dy2("UNDECIDED", 1), new dy2("RESUMED", 2)};
    }

    public static dy2 valueOf(String str) {
        return (dy2) Enum.valueOf(dy2.class, str);
    }

    public static dy2[] values() {
        return (dy2[]) b.clone();
    }
}
