// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kk {
    public static final kk a;
    public static final kk b;
    public static final /* synthetic */ kk[] c;

    static {
        kk kkVar = new kk("STARS", 0);
        a = kkVar;
        kk kkVar2 = new kk("TON", 1);
        b = kkVar2;
        c = new kk[]{kkVar, kkVar2};
    }

    public static kk valueOf(String str) {
        return (kk) Enum.valueOf(kk.class, str);
    }

    public static kk[] values() {
        return (kk[]) c.clone();
    }
}
