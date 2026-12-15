// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gva {
    public static final gva a;
    public static final gva b;
    public static final /* synthetic */ gva[] c;

    static {
        gva gvaVar = new gva("GLASS", 0);
        a = gvaVar;
        gva gvaVar2 = new gva("ACCENT", 1);
        b = gvaVar2;
        c = new gva[]{gvaVar, gvaVar2};
    }

    public static gva valueOf(String str) {
        return (gva) Enum.valueOf(gva.class, str);
    }

    public static gva[] values() {
        return (gva[]) c.clone();
    }
}
