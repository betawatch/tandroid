// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dva {
    public static final dva a;
    public static final dva b;
    public static final /* synthetic */ dva[] c;

    static {
        dva dvaVar = new dva("GLASS", 0);
        a = dvaVar;
        dva dvaVar2 = new dva("ACCENT", 1);
        b = dvaVar2;
        c = new dva[]{dvaVar, dvaVar2};
    }

    public static dva valueOf(String str) {
        return (dva) Enum.valueOf(dva.class, str);
    }

    public static dva[] values() {
        return (dva[]) c.clone();
    }
}
