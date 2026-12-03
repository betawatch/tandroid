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
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class t9d {
    public static final p9d c;
    public static final q9d d;
    public static final r9d e;
    public static final /* synthetic */ t9d[] f;
    public final u9d a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    t9d EF0;

    /* JADX INFO: Fake field, exist only in values array */
    t9d EF1;

    /* JADX INFO: Fake field, exist only in values array */
    t9d EF2;

    static {
        t9d t9dVar = new t9d("DOUBLE", 0, u9d.d, 1);
        t9d t9dVar2 = new t9d("FLOAT", 1, u9d.c, 5);
        u9d u9dVar = u9d.b;
        t9d t9dVar3 = new t9d("INT64", 2, u9dVar, 0);
        t9d t9dVar4 = new t9d("UINT64", 3, u9dVar, 0);
        u9d u9dVar2 = u9d.a;
        t9d t9dVar5 = new t9d("INT32", 4, u9dVar2, 0);
        t9d t9dVar6 = new t9d("FIXED64", 5, u9dVar, 1);
        t9d t9dVar7 = new t9d("FIXED32", 6, u9dVar2, 5);
        t9d t9dVar8 = new t9d("BOOL", 7, u9d.e, 0);
        p9d p9dVar = new p9d("STRING", 8, u9d.f, 2);
        c = p9dVar;
        u9d u9dVar3 = u9d.r;
        q9d q9dVar = new q9d("GROUP", 9, u9dVar3, 3);
        d = q9dVar;
        r9d r9dVar = new r9d("MESSAGE", 10, u9dVar3, 2);
        e = r9dVar;
        f = new t9d[]{t9dVar, t9dVar2, t9dVar3, t9dVar4, t9dVar5, t9dVar6, t9dVar7, t9dVar8, p9dVar, q9dVar, r9dVar, new s9d("BYTES", 11, u9d.h, 2), new t9d("UINT32", 12, u9dVar2, 0), new t9d("ENUM", 13, u9d.n, 0), new t9d("SFIXED32", 14, u9dVar2, 5), new t9d("SFIXED64", 15, u9dVar, 1), new t9d("SINT32", 16, u9dVar2, 0), new t9d("SINT64", 17, u9dVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t9d(String str, int i, u9d u9dVar, int i2) {
        this.a = u9dVar;
        this.b = i2;
    }

    public static t9d valueOf(String str) {
        return (t9d) Enum.valueOf(t9d.class, str);
    }

    public static t9d[] values() {
        return (t9d[]) f.clone();
    }
}
