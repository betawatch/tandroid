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
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class t8d {
    public static final p8d c;
    public static final q8d d;
    public static final r8d e;
    public static final /* synthetic */ t8d[] f;
    public final u8d a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    t8d EF0;

    /* JADX INFO: Fake field, exist only in values array */
    t8d EF1;

    /* JADX INFO: Fake field, exist only in values array */
    t8d EF2;

    static {
        t8d t8dVar = new t8d("DOUBLE", 0, u8d.d, 1);
        t8d t8dVar2 = new t8d("FLOAT", 1, u8d.c, 5);
        u8d u8dVar = u8d.b;
        t8d t8dVar3 = new t8d("INT64", 2, u8dVar, 0);
        t8d t8dVar4 = new t8d("UINT64", 3, u8dVar, 0);
        u8d u8dVar2 = u8d.a;
        t8d t8dVar5 = new t8d("INT32", 4, u8dVar2, 0);
        t8d t8dVar6 = new t8d("FIXED64", 5, u8dVar, 1);
        t8d t8dVar7 = new t8d("FIXED32", 6, u8dVar2, 5);
        t8d t8dVar8 = new t8d("BOOL", 7, u8d.e, 0);
        p8d p8dVar = new p8d("STRING", 8, u8d.f, 2);
        c = p8dVar;
        u8d u8dVar3 = u8d.r;
        q8d q8dVar = new q8d("GROUP", 9, u8dVar3, 3);
        d = q8dVar;
        r8d r8dVar = new r8d("MESSAGE", 10, u8dVar3, 2);
        e = r8dVar;
        f = new t8d[]{t8dVar, t8dVar2, t8dVar3, t8dVar4, t8dVar5, t8dVar6, t8dVar7, t8dVar8, p8dVar, q8dVar, r8dVar, new s8d("BYTES", 11, u8d.h, 2), new t8d("UINT32", 12, u8dVar2, 0), new t8d("ENUM", 13, u8d.n, 0), new t8d("SFIXED32", 14, u8dVar2, 5), new t8d("SFIXED64", 15, u8dVar, 1), new t8d("SINT32", 16, u8dVar2, 0), new t8d("SINT64", 17, u8dVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t8d(String str, int i, u8d u8dVar, int i2) {
        this.a = u8dVar;
        this.b = i2;
    }

    public static t8d valueOf(String str) {
        return (t8d) Enum.valueOf(t8d.class, str);
    }

    public static t8d[] values() {
        return (t8d[]) f.clone();
    }
}
