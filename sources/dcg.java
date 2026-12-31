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
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class dcg {
    public static final zbg c;
    public static final acg d;
    public static final bcg e;
    public static final /* synthetic */ dcg[] f;
    public final ecg a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    dcg EF0;

    /* JADX INFO: Fake field, exist only in values array */
    dcg EF1;

    /* JADX INFO: Fake field, exist only in values array */
    dcg EF2;

    static {
        dcg dcgVar = new dcg("DOUBLE", 0, ecg.d, 1);
        dcg dcgVar2 = new dcg("FLOAT", 1, ecg.c, 5);
        ecg ecgVar = ecg.b;
        dcg dcgVar3 = new dcg("INT64", 2, ecgVar, 0);
        dcg dcgVar4 = new dcg("UINT64", 3, ecgVar, 0);
        ecg ecgVar2 = ecg.a;
        dcg dcgVar5 = new dcg("INT32", 4, ecgVar2, 0);
        dcg dcgVar6 = new dcg("FIXED64", 5, ecgVar, 1);
        dcg dcgVar7 = new dcg("FIXED32", 6, ecgVar2, 5);
        dcg dcgVar8 = new dcg("BOOL", 7, ecg.e, 0);
        zbg zbgVar = new zbg("STRING", 8, ecg.f, 2);
        c = zbgVar;
        ecg ecgVar3 = ecg.r;
        acg acgVar = new acg("GROUP", 9, ecgVar3, 3);
        d = acgVar;
        bcg bcgVar = new bcg("MESSAGE", 10, ecgVar3, 2);
        e = bcgVar;
        f = new dcg[]{dcgVar, dcgVar2, dcgVar3, dcgVar4, dcgVar5, dcgVar6, dcgVar7, dcgVar8, zbgVar, acgVar, bcgVar, new ccg("BYTES", 11, ecg.h, 2), new dcg("UINT32", 12, ecgVar2, 0), new dcg("ENUM", 13, ecg.n, 0), new dcg("SFIXED32", 14, ecgVar2, 5), new dcg("SFIXED64", 15, ecgVar, 1), new dcg("SINT32", 16, ecgVar2, 0), new dcg("SINT64", 17, ecgVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public dcg(String str, int i, ecg ecgVar, int i2) {
        this.a = ecgVar;
        this.b = i2;
    }

    public static dcg valueOf(String str) {
        return (dcg) Enum.valueOf(dcg.class, str);
    }

    public static dcg[] values() {
        return (dcg[]) f.clone();
    }
}
