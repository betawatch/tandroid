// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class csb {
    public static final csb a;
    public static final csb b;
    public static final csb c;
    public static final /* synthetic */ csb[] d;

    static {
        csb csbVar = new csb("LEFT", 0);
        a = csbVar;
        csb csbVar2 = new csb("CENTER", 1);
        b = csbVar2;
        csb csbVar3 = new csb("RIGHT", 2);
        c = csbVar3;
        d = new csb[]{csbVar, csbVar2, csbVar3};
    }

    public static csb valueOf(String str) {
        return (csb) Enum.valueOf(csb.class, str);
    }

    public static csb[] values() {
        return (csb[]) d.clone();
    }
}
