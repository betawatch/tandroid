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
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class aed {
    public static final wdd c;
    public static final xdd d;
    public static final ydd e;
    public static final /* synthetic */ aed[] f;
    public final bed a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    aed EF0;

    /* JADX INFO: Fake field, exist only in values array */
    aed EF1;

    /* JADX INFO: Fake field, exist only in values array */
    aed EF2;

    static {
        aed aedVar = new aed("DOUBLE", 0, bed.d, 1);
        aed aedVar2 = new aed("FLOAT", 1, bed.c, 5);
        bed bedVar = bed.b;
        aed aedVar3 = new aed("INT64", 2, bedVar, 0);
        aed aedVar4 = new aed("UINT64", 3, bedVar, 0);
        bed bedVar2 = bed.a;
        aed aedVar5 = new aed("INT32", 4, bedVar2, 0);
        aed aedVar6 = new aed("FIXED64", 5, bedVar, 1);
        aed aedVar7 = new aed("FIXED32", 6, bedVar2, 5);
        aed aedVar8 = new aed("BOOL", 7, bed.e, 0);
        wdd wddVar = new wdd("STRING", 8, bed.f, 2);
        c = wddVar;
        bed bedVar3 = bed.r;
        xdd xddVar = new xdd("GROUP", 9, bedVar3, 3);
        d = xddVar;
        ydd yddVar = new ydd("MESSAGE", 10, bedVar3, 2);
        e = yddVar;
        f = new aed[]{aedVar, aedVar2, aedVar3, aedVar4, aedVar5, aedVar6, aedVar7, aedVar8, wddVar, xddVar, yddVar, new zdd("BYTES", 11, bed.h, 2), new aed("UINT32", 12, bedVar2, 0), new aed("ENUM", 13, bed.n, 0), new aed("SFIXED32", 14, bedVar2, 5), new aed("SFIXED64", 15, bedVar, 1), new aed("SINT32", 16, bedVar2, 0), new aed("SINT64", 17, bedVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public aed(String str, int i, bed bedVar, int i2) {
        this.a = bedVar;
        this.b = i2;
    }

    public static aed valueOf(String str) {
        return (aed) Enum.valueOf(aed.class, str);
    }

    public static aed[] values() {
        return (aed[]) f.clone();
    }
}
