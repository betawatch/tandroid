// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bra {
    public static final bra a;
    public static final bra b;
    public static final /* synthetic */ bra[] c;

    static {
        bra braVar = new bra("ICON", 0);
        a = braVar;
        bra braVar2 = new bra("TEXT", 1);
        b = braVar2;
        c = new bra[]{braVar, braVar2};
    }

    public static bra valueOf(String str) {
        return (bra) Enum.valueOf(bra.class, str);
    }

    public static bra[] values() {
        return (bra[]) c.clone();
    }
}
