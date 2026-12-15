// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fva {
    public static final fva a;
    public static final fva b;
    public static final /* synthetic */ fva[] c;

    static {
        fva fvaVar = new fva("ICON", 0);
        a = fvaVar;
        fva fvaVar2 = new fva("TEXT", 1);
        b = fvaVar2;
        c = new fva[]{fvaVar, fvaVar2};
    }

    public static fva valueOf(String str) {
        return (fva) Enum.valueOf(fva.class, str);
    }

    public static fva[] values() {
        return (fva[]) c.clone();
    }
}
