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
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class u8d {
    public static final q8d c;
    public static final r8d d;
    public static final s8d e;
    public static final /* synthetic */ u8d[] f;
    public final v8d a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    u8d EF0;

    /* JADX INFO: Fake field, exist only in values array */
    u8d EF1;

    /* JADX INFO: Fake field, exist only in values array */
    u8d EF2;

    static {
        u8d u8dVar = new u8d("DOUBLE", 0, v8d.d, 1);
        u8d u8dVar2 = new u8d("FLOAT", 1, v8d.c, 5);
        v8d v8dVar = v8d.b;
        u8d u8dVar3 = new u8d("INT64", 2, v8dVar, 0);
        u8d u8dVar4 = new u8d("UINT64", 3, v8dVar, 0);
        v8d v8dVar2 = v8d.a;
        u8d u8dVar5 = new u8d("INT32", 4, v8dVar2, 0);
        u8d u8dVar6 = new u8d("FIXED64", 5, v8dVar, 1);
        u8d u8dVar7 = new u8d("FIXED32", 6, v8dVar2, 5);
        u8d u8dVar8 = new u8d("BOOL", 7, v8d.e, 0);
        q8d q8dVar = new q8d("STRING", 8, v8d.f, 2);
        c = q8dVar;
        v8d v8dVar3 = v8d.r;
        r8d r8dVar = new r8d("GROUP", 9, v8dVar3, 3);
        d = r8dVar;
        s8d s8dVar = new s8d("MESSAGE", 10, v8dVar3, 2);
        e = s8dVar;
        f = new u8d[]{u8dVar, u8dVar2, u8dVar3, u8dVar4, u8dVar5, u8dVar6, u8dVar7, u8dVar8, q8dVar, r8dVar, s8dVar, new t8d("BYTES", 11, v8d.h, 2), new u8d("UINT32", 12, v8dVar2, 0), new u8d("ENUM", 13, v8d.n, 0), new u8d("SFIXED32", 14, v8dVar2, 5), new u8d("SFIXED64", 15, v8dVar, 1), new u8d("SINT32", 16, v8dVar2, 0), new u8d("SINT64", 17, v8dVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u8d(String str, int i, v8d v8dVar, int i2) {
        this.a = v8dVar;
        this.b = i2;
    }

    public static u8d valueOf(String str) {
        return (u8d) Enum.valueOf(u8d.class, str);
    }

    public static u8d[] values() {
        return (u8d[]) f.clone();
    }
}
