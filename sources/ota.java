// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ota {
    public static final ota a;
    public static final ota b;
    public static final /* synthetic */ ota[] c;

    static {
        ota otaVar = new ota("GLASS", 0);
        a = otaVar;
        ota otaVar2 = new ota("ACCENT", 1);
        b = otaVar2;
        c = new ota[]{otaVar, otaVar2};
    }

    public static ota valueOf(String str) {
        return (ota) Enum.valueOf(ota.class, str);
    }

    public static ota[] values() {
        return (ota[]) c.clone();
    }
}
