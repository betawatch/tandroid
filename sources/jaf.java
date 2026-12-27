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
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class jaf {
    public static final faf c;
    public static final gaf d;
    public static final haf e;
    public static final /* synthetic */ jaf[] f;
    public final kaf a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    jaf EF0;

    /* JADX INFO: Fake field, exist only in values array */
    jaf EF1;

    /* JADX INFO: Fake field, exist only in values array */
    jaf EF2;

    static {
        jaf jafVar = new jaf("DOUBLE", 0, kaf.d, 1);
        jaf jafVar2 = new jaf("FLOAT", 1, kaf.c, 5);
        kaf kafVar = kaf.b;
        jaf jafVar3 = new jaf("INT64", 2, kafVar, 0);
        jaf jafVar4 = new jaf("UINT64", 3, kafVar, 0);
        kaf kafVar2 = kaf.a;
        jaf jafVar5 = new jaf("INT32", 4, kafVar2, 0);
        jaf jafVar6 = new jaf("FIXED64", 5, kafVar, 1);
        jaf jafVar7 = new jaf("FIXED32", 6, kafVar2, 5);
        jaf jafVar8 = new jaf("BOOL", 7, kaf.e, 0);
        faf fafVar = new faf("STRING", 8, kaf.f, 2);
        c = fafVar;
        kaf kafVar3 = kaf.r;
        gaf gafVar = new gaf("GROUP", 9, kafVar3, 3);
        d = gafVar;
        haf hafVar = new haf("MESSAGE", 10, kafVar3, 2);
        e = hafVar;
        f = new jaf[]{jafVar, jafVar2, jafVar3, jafVar4, jafVar5, jafVar6, jafVar7, jafVar8, fafVar, gafVar, hafVar, new iaf("BYTES", 11, kaf.h, 2), new jaf("UINT32", 12, kafVar2, 0), new jaf("ENUM", 13, kaf.n, 0), new jaf("SFIXED32", 14, kafVar2, 5), new jaf("SFIXED64", 15, kafVar, 1), new jaf("SINT32", 16, kafVar2, 0), new jaf("SINT64", 17, kafVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public jaf(String str, int i, kaf kafVar, int i2) {
        this.a = kafVar;
        this.b = i2;
    }

    public static jaf valueOf(String str) {
        return (jaf) Enum.valueOf(jaf.class, str);
    }

    public static jaf[] values() {
        return (jaf[]) f.clone();
    }
}
