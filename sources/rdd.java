// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class rdd {
    public static final ndd c;
    public static final odd d;
    public static final pdd e;
    public static final /* synthetic */ rdd[] f;
    public final sdd a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    rdd EF0;

    /* JADX INFO: Fake field, exist only in values array */
    rdd EF1;

    /* JADX INFO: Fake field, exist only in values array */
    rdd EF2;

    static {
        rdd rddVar = new rdd("DOUBLE", 0, sdd.d, 1);
        rdd rddVar2 = new rdd("FLOAT", 1, sdd.c, 5);
        sdd sddVar = sdd.b;
        rdd rddVar3 = new rdd("INT64", 2, sddVar, 0);
        rdd rddVar4 = new rdd("UINT64", 3, sddVar, 0);
        sdd sddVar2 = sdd.a;
        rdd rddVar5 = new rdd("INT32", 4, sddVar2, 0);
        rdd rddVar6 = new rdd("FIXED64", 5, sddVar, 1);
        rdd rddVar7 = new rdd("FIXED32", 6, sddVar2, 5);
        rdd rddVar8 = new rdd("BOOL", 7, sdd.e, 0);
        ndd nddVar = new ndd("STRING", 8, sdd.f, 2);
        c = nddVar;
        sdd sddVar3 = sdd.r;
        odd oddVar = new odd("GROUP", 9, sddVar3, 3);
        d = oddVar;
        pdd pddVar = new pdd("MESSAGE", 10, sddVar3, 2);
        e = pddVar;
        f = new rdd[]{rddVar, rddVar2, rddVar3, rddVar4, rddVar5, rddVar6, rddVar7, rddVar8, nddVar, oddVar, pddVar, new qdd("BYTES", 11, sdd.h, 2), new rdd("UINT32", 12, sddVar2, 0), new rdd("ENUM", 13, sdd.n, 0), new rdd("SFIXED32", 14, sddVar2, 5), new rdd("SFIXED64", 15, sddVar, 1), new rdd("SINT32", 16, sddVar2, 0), new rdd("SINT64", 17, sddVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rdd(String str, int i, sdd sddVar, int i2) {
        this.a = sddVar;
        this.b = i2;
    }

    public static rdd valueOf(String str) {
        return (rdd) Enum.valueOf(rdd.class, str);
    }

    public static rdd[] values() {
        return (rdd[]) f.clone();
    }
}
