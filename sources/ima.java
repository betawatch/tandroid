// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ima {
    public static final ima a;
    public static final ima b;
    public static final /* synthetic */ ima[] c;

    static {
        ima imaVar = new ima("GENERAL", 0);
        a = imaVar;
        ima imaVar2 = new ima("FALLBACK", 1);
        b = imaVar2;
        c = new ima[]{imaVar, imaVar2};
    }

    public static ima valueOf(String str) {
        return (ima) Enum.valueOf(ima.class, str);
    }

    public static ima[] values() {
        return (ima[]) c.clone();
    }
}
