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
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class eed {
    public static final aed c;
    public static final bed d;
    public static final ced e;
    public static final /* synthetic */ eed[] f;
    public final fed a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    eed EF0;

    /* JADX INFO: Fake field, exist only in values array */
    eed EF1;

    /* JADX INFO: Fake field, exist only in values array */
    eed EF2;

    static {
        eed eedVar = new eed("DOUBLE", 0, fed.d, 1);
        eed eedVar2 = new eed("FLOAT", 1, fed.c, 5);
        fed fedVar = fed.b;
        eed eedVar3 = new eed("INT64", 2, fedVar, 0);
        eed eedVar4 = new eed("UINT64", 3, fedVar, 0);
        fed fedVar2 = fed.a;
        eed eedVar5 = new eed("INT32", 4, fedVar2, 0);
        eed eedVar6 = new eed("FIXED64", 5, fedVar, 1);
        eed eedVar7 = new eed("FIXED32", 6, fedVar2, 5);
        eed eedVar8 = new eed("BOOL", 7, fed.e, 0);
        aed aedVar = new aed("STRING", 8, fed.f, 2);
        c = aedVar;
        fed fedVar3 = fed.r;
        bed bedVar = new bed("GROUP", 9, fedVar3, 3);
        d = bedVar;
        ced cedVar = new ced("MESSAGE", 10, fedVar3, 2);
        e = cedVar;
        f = new eed[]{eedVar, eedVar2, eedVar3, eedVar4, eedVar5, eedVar6, eedVar7, eedVar8, aedVar, bedVar, cedVar, new ded("BYTES", 11, fed.h, 2), new eed("UINT32", 12, fedVar2, 0), new eed("ENUM", 13, fed.n, 0), new eed("SFIXED32", 14, fedVar2, 5), new eed("SFIXED64", 15, fedVar, 1), new eed("SINT32", 16, fedVar2, 0), new eed("SINT64", 17, fedVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public eed(String str, int i, fed fedVar, int i2) {
        this.a = fedVar;
        this.b = i2;
    }

    public static eed valueOf(String str) {
        return (eed) Enum.valueOf(eed.class, str);
    }

    public static eed[] values() {
        return (eed[]) f.clone();
    }
}
