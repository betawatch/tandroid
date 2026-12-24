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
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class erd {
    public static final ard c;
    public static final brd d;
    public static final crd e;
    public static final /* synthetic */ erd[] f;
    public final frd a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    erd EF0;

    /* JADX INFO: Fake field, exist only in values array */
    erd EF1;

    /* JADX INFO: Fake field, exist only in values array */
    erd EF2;

    static {
        erd erdVar = new erd("DOUBLE", 0, frd.d, 1);
        erd erdVar2 = new erd("FLOAT", 1, frd.c, 5);
        frd frdVar = frd.b;
        erd erdVar3 = new erd("INT64", 2, frdVar, 0);
        erd erdVar4 = new erd("UINT64", 3, frdVar, 0);
        frd frdVar2 = frd.a;
        erd erdVar5 = new erd("INT32", 4, frdVar2, 0);
        erd erdVar6 = new erd("FIXED64", 5, frdVar, 1);
        erd erdVar7 = new erd("FIXED32", 6, frdVar2, 5);
        erd erdVar8 = new erd("BOOL", 7, frd.e, 0);
        ard ardVar = new ard("STRING", 8, frd.f, 2);
        c = ardVar;
        frd frdVar3 = frd.r;
        brd brdVar = new brd("GROUP", 9, frdVar3, 3);
        d = brdVar;
        crd crdVar = new crd("MESSAGE", 10, frdVar3, 2);
        e = crdVar;
        f = new erd[]{erdVar, erdVar2, erdVar3, erdVar4, erdVar5, erdVar6, erdVar7, erdVar8, ardVar, brdVar, crdVar, new drd("BYTES", 11, frd.h, 2), new erd("UINT32", 12, frdVar2, 0), new erd("ENUM", 13, frd.n, 0), new erd("SFIXED32", 14, frdVar2, 5), new erd("SFIXED64", 15, frdVar, 1), new erd("SINT32", 16, frdVar2, 0), new erd("SINT64", 17, frdVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public erd(String str, int i, frd frdVar, int i2) {
        this.a = frdVar;
        this.b = i2;
    }

    public static erd valueOf(String str) {
        return (erd) Enum.valueOf(erd.class, str);
    }

    public static erd[] values() {
        return (erd[]) f.clone();
    }
}
