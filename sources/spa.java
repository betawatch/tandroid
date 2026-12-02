// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
