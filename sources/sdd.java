// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sdd {
    public static final sdd a;
    public static final sdd b;
    public static final sdd c;
    public static final sdd d;
    public static final sdd e;
    public static final sdd f;
    public static final sdd h;
    public static final sdd n;
    public static final sdd r;
    public static final /* synthetic */ sdd[] s;

    static {
        sdd sddVar = new sdd("INT", 0);
        a = sddVar;
        sdd sddVar2 = new sdd("LONG", 1);
        b = sddVar2;
        sdd sddVar3 = new sdd("FLOAT", 2);
        c = sddVar3;
        sdd sddVar4 = new sdd("DOUBLE", 3);
        d = sddVar4;
        sdd sddVar5 = new sdd("BOOLEAN", 4);
        e = sddVar5;
        sdd sddVar6 = new sdd("STRING", 5);
        f = sddVar6;
        z61 z61Var = z61.c;
        sdd sddVar7 = new sdd("BYTE_STRING", 6);
        h = sddVar7;
        sdd sddVar8 = new sdd("ENUM", 7);
        n = sddVar8;
        sdd sddVar9 = new sdd("MESSAGE", 8);
        r = sddVar9;
        s = new sdd[]{sddVar, sddVar2, sddVar3, sddVar4, sddVar5, sddVar6, sddVar7, sddVar8, sddVar9};
    }

    public static sdd valueOf(String str) {
        return (sdd) Enum.valueOf(sdd.class, str);
    }

    public static sdd[] values() {
        return (sdd[]) s.clone();
    }
}
