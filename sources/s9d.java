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
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class s9d {
    public static final o9d c;
    public static final p9d d;
    public static final q9d e;
    public static final /* synthetic */ s9d[] f;
    public final t9d a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    s9d EF0;

    /* JADX INFO: Fake field, exist only in values array */
    s9d EF1;

    /* JADX INFO: Fake field, exist only in values array */
    s9d EF2;

    static {
        s9d s9dVar = new s9d("DOUBLE", 0, t9d.d, 1);
        s9d s9dVar2 = new s9d("FLOAT", 1, t9d.c, 5);
        t9d t9dVar = t9d.b;
        s9d s9dVar3 = new s9d("INT64", 2, t9dVar, 0);
        s9d s9dVar4 = new s9d("UINT64", 3, t9dVar, 0);
        t9d t9dVar2 = t9d.a;
        s9d s9dVar5 = new s9d("INT32", 4, t9dVar2, 0);
        s9d s9dVar6 = new s9d("FIXED64", 5, t9dVar, 1);
        s9d s9dVar7 = new s9d("FIXED32", 6, t9dVar2, 5);
        s9d s9dVar8 = new s9d("BOOL", 7, t9d.e, 0);
        o9d o9dVar = new o9d("STRING", 8, t9d.f, 2);
        c = o9dVar;
        t9d t9dVar3 = t9d.r;
        p9d p9dVar = new p9d("GROUP", 9, t9dVar3, 3);
        d = p9dVar;
        q9d q9dVar = new q9d("MESSAGE", 10, t9dVar3, 2);
        e = q9dVar;
        f = new s9d[]{s9dVar, s9dVar2, s9dVar3, s9dVar4, s9dVar5, s9dVar6, s9dVar7, s9dVar8, o9dVar, p9dVar, q9dVar, new r9d("BYTES", 11, t9d.h, 2), new s9d("UINT32", 12, t9dVar2, 0), new s9d("ENUM", 13, t9d.n, 0), new s9d("SFIXED32", 14, t9dVar2, 5), new s9d("SFIXED64", 15, t9dVar, 1), new s9d("SINT32", 16, t9dVar2, 0), new s9d("SINT64", 17, t9dVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s9d(String str, int i, t9d t9dVar, int i2) {
        this.a = t9dVar;
        this.b = i2;
    }

    public static s9d valueOf(String str) {
        return (s9d) Enum.valueOf(s9d.class, str);
    }

    public static s9d[] values() {
        return (s9d[]) f.clone();
    }
}
