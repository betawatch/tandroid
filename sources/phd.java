// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class phd {
    public static final phd a;
    public static final phd b;
    public static final phd c;
    public static final phd d;
    public static final phd e;
    public static final phd f;
    public static final phd h;
    public static final phd n;
    public static final phd r;
    public static final /* synthetic */ phd[] s;

    static {
        phd phdVar = new phd("INT", 0);
        a = phdVar;
        phd phdVar2 = new phd("LONG", 1);
        b = phdVar2;
        phd phdVar3 = new phd("FLOAT", 2);
        c = phdVar3;
        phd phdVar4 = new phd("DOUBLE", 3);
        d = phdVar4;
        phd phdVar5 = new phd("BOOLEAN", 4);
        e = phdVar5;
        phd phdVar6 = new phd("STRING", 5);
        f = phdVar6;
        w61 w61Var = w61.c;
        phd phdVar7 = new phd("BYTE_STRING", 6);
        h = phdVar7;
        phd phdVar8 = new phd("ENUM", 7);
        n = phdVar8;
        phd phdVar9 = new phd("MESSAGE", 8);
        r = phdVar9;
        s = new phd[]{phdVar, phdVar2, phdVar3, phdVar4, phdVar5, phdVar6, phdVar7, phdVar8, phdVar9};
    }

    public static phd valueOf(String str) {
        return (phd) Enum.valueOf(phd.class, str);
    }

    public static phd[] values() {
        return (phd[]) s.clone();
    }
}
