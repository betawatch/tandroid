// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n1a {
    public static final n1a a;
    public static final n1a b;
    public static final /* synthetic */ n1a[] c;

    static {
        n1a n1aVar = new n1a("LINE", 0);
        a = n1aVar;
        n1a n1aVar2 = new n1a("TAB", 1);
        b = n1aVar2;
        c = new n1a[]{n1aVar, n1aVar2};
    }

    public static n1a valueOf(String str) {
        return (n1a) Enum.valueOf(n1a.class, str);
    }

    public static n1a[] values() {
        return (n1a[]) c.clone();
    }
}
