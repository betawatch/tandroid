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
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class ced {
    public static final ydd c;
    public static final zdd d;
    public static final aed e;
    public static final /* synthetic */ ced[] f;
    public final ded a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    ced EF0;

    /* JADX INFO: Fake field, exist only in values array */
    ced EF1;

    /* JADX INFO: Fake field, exist only in values array */
    ced EF2;

    static {
        ced cedVar = new ced("DOUBLE", 0, ded.d, 1);
        ced cedVar2 = new ced("FLOAT", 1, ded.c, 5);
        ded dedVar = ded.b;
        ced cedVar3 = new ced("INT64", 2, dedVar, 0);
        ced cedVar4 = new ced("UINT64", 3, dedVar, 0);
        ded dedVar2 = ded.a;
        ced cedVar5 = new ced("INT32", 4, dedVar2, 0);
        ced cedVar6 = new ced("FIXED64", 5, dedVar, 1);
        ced cedVar7 = new ced("FIXED32", 6, dedVar2, 5);
        ced cedVar8 = new ced("BOOL", 7, ded.e, 0);
        ydd yddVar = new ydd("STRING", 8, ded.f, 2);
        c = yddVar;
        ded dedVar3 = ded.r;
        zdd zddVar = new zdd("GROUP", 9, dedVar3, 3);
        d = zddVar;
        aed aedVar = new aed("MESSAGE", 10, dedVar3, 2);
        e = aedVar;
        f = new ced[]{cedVar, cedVar2, cedVar3, cedVar4, cedVar5, cedVar6, cedVar7, cedVar8, yddVar, zddVar, aedVar, new bed("BYTES", 11, ded.h, 2), new ced("UINT32", 12, dedVar2, 0), new ced("ENUM", 13, ded.n, 0), new ced("SFIXED32", 14, dedVar2, 5), new ced("SFIXED64", 15, dedVar, 1), new ced("SINT32", 16, dedVar2, 0), new ced("SINT64", 17, dedVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ced(String str, int i, ded dedVar, int i2) {
        this.a = dedVar;
        this.b = i2;
    }

    public static ced valueOf(String str) {
        return (ced) Enum.valueOf(ced.class, str);
    }

    public static ced[] values() {
        return (ced[]) f.clone();
    }
}
