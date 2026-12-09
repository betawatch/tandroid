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
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class gcd {
    public static final ccd c;
    public static final dcd d;
    public static final ecd e;
    public static final /* synthetic */ gcd[] f;
    public final hcd a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    gcd EF0;

    /* JADX INFO: Fake field, exist only in values array */
    gcd EF1;

    /* JADX INFO: Fake field, exist only in values array */
    gcd EF2;

    static {
        gcd gcdVar = new gcd("DOUBLE", 0, hcd.d, 1);
        gcd gcdVar2 = new gcd("FLOAT", 1, hcd.c, 5);
        hcd hcdVar = hcd.b;
        gcd gcdVar3 = new gcd("INT64", 2, hcdVar, 0);
        gcd gcdVar4 = new gcd("UINT64", 3, hcdVar, 0);
        hcd hcdVar2 = hcd.a;
        gcd gcdVar5 = new gcd("INT32", 4, hcdVar2, 0);
        gcd gcdVar6 = new gcd("FIXED64", 5, hcdVar, 1);
        gcd gcdVar7 = new gcd("FIXED32", 6, hcdVar2, 5);
        gcd gcdVar8 = new gcd("BOOL", 7, hcd.e, 0);
        ccd ccdVar = new ccd("STRING", 8, hcd.f, 2);
        c = ccdVar;
        hcd hcdVar3 = hcd.r;
        dcd dcdVar = new dcd("GROUP", 9, hcdVar3, 3);
        d = dcdVar;
        ecd ecdVar = new ecd("MESSAGE", 10, hcdVar3, 2);
        e = ecdVar;
        f = new gcd[]{gcdVar, gcdVar2, gcdVar3, gcdVar4, gcdVar5, gcdVar6, gcdVar7, gcdVar8, ccdVar, dcdVar, ecdVar, new fcd("BYTES", 11, hcd.h, 2), new gcd("UINT32", 12, hcdVar2, 0), new gcd("ENUM", 13, hcd.n, 0), new gcd("SFIXED32", 14, hcdVar2, 5), new gcd("SFIXED64", 15, hcdVar, 1), new gcd("SINT32", 16, hcdVar2, 0), new gcd("SINT64", 17, hcdVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public gcd(String str, int i, hcd hcdVar, int i2) {
        this.a = hcdVar;
        this.b = i2;
    }

    public static gcd valueOf(String str) {
        return (gcd) Enum.valueOf(gcd.class, str);
    }

    public static gcd[] values() {
        return (gcd[]) f.clone();
    }
}
