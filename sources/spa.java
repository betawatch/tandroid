// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class spa {
    public static final spa a;
    public static final spa b;
    public static final /* synthetic */ spa[] c;

    static {
        spa spaVar = new spa("DEFAULT", 0);
        a = spaVar;
        spa spaVar2 = new spa("RECORDING", 1);
        b = spaVar2;
        c = new spa[]{spaVar, spaVar2};
    }

    public static spa valueOf(String str) {
        return (spa) Enum.valueOf(spa.class, str);
    }

    public static spa[] values() {
        return (spa[]) c.clone();
    }
}
