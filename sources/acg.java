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
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class acg {
    public static final wbg c;
    public static final xbg d;
    public static final ybg e;
    public static final /* synthetic */ acg[] f;
    public final bcg a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    acg EF0;

    /* JADX INFO: Fake field, exist only in values array */
    acg EF1;

    /* JADX INFO: Fake field, exist only in values array */
    acg EF2;

    static {
        acg acgVar = new acg("DOUBLE", 0, bcg.d, 1);
        acg acgVar2 = new acg("FLOAT", 1, bcg.c, 5);
        bcg bcgVar = bcg.b;
        acg acgVar3 = new acg("INT64", 2, bcgVar, 0);
        acg acgVar4 = new acg("UINT64", 3, bcgVar, 0);
        bcg bcgVar2 = bcg.a;
        acg acgVar5 = new acg("INT32", 4, bcgVar2, 0);
        acg acgVar6 = new acg("FIXED64", 5, bcgVar, 1);
        acg acgVar7 = new acg("FIXED32", 6, bcgVar2, 5);
        acg acgVar8 = new acg("BOOL", 7, bcg.e, 0);
        wbg wbgVar = new wbg("STRING", 8, bcg.f, 2);
        c = wbgVar;
        bcg bcgVar3 = bcg.r;
        xbg xbgVar = new xbg("GROUP", 9, bcgVar3, 3);
        d = xbgVar;
        ybg ybgVar = new ybg("MESSAGE", 10, bcgVar3, 2);
        e = ybgVar;
        f = new acg[]{acgVar, acgVar2, acgVar3, acgVar4, acgVar5, acgVar6, acgVar7, acgVar8, wbgVar, xbgVar, ybgVar, new zbg("BYTES", 11, bcg.h, 2), new acg("UINT32", 12, bcgVar2, 0), new acg("ENUM", 13, bcg.n, 0), new acg("SFIXED32", 14, bcgVar2, 5), new acg("SFIXED64", 15, bcgVar, 1), new acg("SINT32", 16, bcgVar2, 0), new acg("SINT64", 17, bcgVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public acg(String str, int i, bcg bcgVar, int i2) {
        this.a = bcgVar;
        this.b = i2;
    }

    public static acg valueOf(String str) {
        return (acg) Enum.valueOf(acg.class, str);
    }

    public static acg[] values() {
        return (acg[]) f.clone();
    }
}
