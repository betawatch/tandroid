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
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class i6d {
    public static final e6d c;
    public static final f6d d;
    public static final g6d e;
    public static final /* synthetic */ i6d[] f;
    public final j6d a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    i6d EF0;

    /* JADX INFO: Fake field, exist only in values array */
    i6d EF1;

    /* JADX INFO: Fake field, exist only in values array */
    i6d EF2;

    static {
        i6d i6dVar = new i6d("DOUBLE", 0, j6d.d, 1);
        i6d i6dVar2 = new i6d("FLOAT", 1, j6d.c, 5);
        j6d j6dVar = j6d.b;
        i6d i6dVar3 = new i6d("INT64", 2, j6dVar, 0);
        i6d i6dVar4 = new i6d("UINT64", 3, j6dVar, 0);
        j6d j6dVar2 = j6d.a;
        i6d i6dVar5 = new i6d("INT32", 4, j6dVar2, 0);
        i6d i6dVar6 = new i6d("FIXED64", 5, j6dVar, 1);
        i6d i6dVar7 = new i6d("FIXED32", 6, j6dVar2, 5);
        i6d i6dVar8 = new i6d("BOOL", 7, j6d.e, 0);
        e6d e6dVar = new e6d("STRING", 8, j6d.f, 2);
        c = e6dVar;
        j6d j6dVar3 = j6d.r;
        f6d f6dVar = new f6d("GROUP", 9, j6dVar3, 3);
        d = f6dVar;
        g6d g6dVar = new g6d("MESSAGE", 10, j6dVar3, 2);
        e = g6dVar;
        f = new i6d[]{i6dVar, i6dVar2, i6dVar3, i6dVar4, i6dVar5, i6dVar6, i6dVar7, i6dVar8, e6dVar, f6dVar, g6dVar, new h6d("BYTES", 11, j6d.h, 2), new i6d("UINT32", 12, j6dVar2, 0), new i6d("ENUM", 13, j6d.n, 0), new i6d("SFIXED32", 14, j6dVar2, 5), new i6d("SFIXED64", 15, j6dVar, 1), new i6d("SINT32", 16, j6dVar2, 0), new i6d("SINT64", 17, j6dVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i6d(String str, int i, j6d j6dVar, int i2) {
        this.a = j6dVar;
        this.b = i2;
    }

    public static i6d valueOf(String str) {
        return (i6d) Enum.valueOf(i6d.class, str);
    }

    public static i6d[] values() {
        return (i6d[]) f.clone();
    }
}
