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
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class u8f {
    public static final q8f c;
    public static final r8f d;
    public static final s8f e;
    public static final /* synthetic */ u8f[] f;
    public final v8f a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    u8f EF0;

    /* JADX INFO: Fake field, exist only in values array */
    u8f EF1;

    /* JADX INFO: Fake field, exist only in values array */
    u8f EF2;

    static {
        u8f u8fVar = new u8f("DOUBLE", 0, v8f.d, 1);
        u8f u8fVar2 = new u8f("FLOAT", 1, v8f.c, 5);
        v8f v8fVar = v8f.b;
        u8f u8fVar3 = new u8f("INT64", 2, v8fVar, 0);
        u8f u8fVar4 = new u8f("UINT64", 3, v8fVar, 0);
        v8f v8fVar2 = v8f.a;
        u8f u8fVar5 = new u8f("INT32", 4, v8fVar2, 0);
        u8f u8fVar6 = new u8f("FIXED64", 5, v8fVar, 1);
        u8f u8fVar7 = new u8f("FIXED32", 6, v8fVar2, 5);
        u8f u8fVar8 = new u8f("BOOL", 7, v8f.e, 0);
        q8f q8fVar = new q8f("STRING", 8, v8f.f, 2);
        c = q8fVar;
        v8f v8fVar3 = v8f.r;
        r8f r8fVar = new r8f("GROUP", 9, v8fVar3, 3);
        d = r8fVar;
        s8f s8fVar = new s8f("MESSAGE", 10, v8fVar3, 2);
        e = s8fVar;
        f = new u8f[]{u8fVar, u8fVar2, u8fVar3, u8fVar4, u8fVar5, u8fVar6, u8fVar7, u8fVar8, q8fVar, r8fVar, s8fVar, new t8f("BYTES", 11, v8f.h, 2), new u8f("UINT32", 12, v8fVar2, 0), new u8f("ENUM", 13, v8f.n, 0), new u8f("SFIXED32", 14, v8fVar2, 5), new u8f("SFIXED64", 15, v8fVar, 1), new u8f("SINT32", 16, v8fVar2, 0), new u8f("SINT64", 17, v8fVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u8f(String str, int i, v8f v8fVar, int i2) {
        this.a = v8fVar;
        this.b = i2;
    }

    public static u8f valueOf(String str) {
        return (u8f) Enum.valueOf(u8f.class, str);
    }

    public static u8f[] values() {
        return (u8f[]) f.clone();
    }
}
