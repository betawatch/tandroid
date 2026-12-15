// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bed {
    public static final bed a;
    public static final bed b;
    public static final bed c;
    public static final bed d;
    public static final bed e;
    public static final bed f;
    public static final bed h;
    public static final bed n;
    public static final bed r;
    public static final /* synthetic */ bed[] s;

    static {
        bed bedVar = new bed("INT", 0);
        a = bedVar;
        bed bedVar2 = new bed("LONG", 1);
        b = bedVar2;
        bed bedVar3 = new bed("FLOAT", 2);
        c = bedVar3;
        bed bedVar4 = new bed("DOUBLE", 3);
        d = bedVar4;
        bed bedVar5 = new bed("BOOLEAN", 4);
        e = bedVar5;
        bed bedVar6 = new bed("STRING", 5);
        f = bedVar6;
        z61 z61Var = z61.c;
        bed bedVar7 = new bed("BYTE_STRING", 6);
        h = bedVar7;
        bed bedVar8 = new bed("ENUM", 7);
        n = bedVar8;
        bed bedVar9 = new bed("MESSAGE", 8);
        r = bedVar9;
        s = new bed[]{bedVar, bedVar2, bedVar3, bedVar4, bedVar5, bedVar6, bedVar7, bedVar8, bedVar9};
    }

    public static bed valueOf(String str) {
        return (bed) Enum.valueOf(bed.class, str);
    }

    public static bed[] values() {
        return (bed[]) s.clone();
    }
}
