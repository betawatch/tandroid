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
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class ohd {
    public static final khd c;
    public static final lhd d;
    public static final mhd e;
    public static final /* synthetic */ ohd[] f;
    public final phd a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    ohd EF0;

    /* JADX INFO: Fake field, exist only in values array */
    ohd EF1;

    /* JADX INFO: Fake field, exist only in values array */
    ohd EF2;

    static {
        ohd ohdVar = new ohd("DOUBLE", 0, phd.d, 1);
        ohd ohdVar2 = new ohd("FLOAT", 1, phd.c, 5);
        phd phdVar = phd.b;
        ohd ohdVar3 = new ohd("INT64", 2, phdVar, 0);
        ohd ohdVar4 = new ohd("UINT64", 3, phdVar, 0);
        phd phdVar2 = phd.a;
        ohd ohdVar5 = new ohd("INT32", 4, phdVar2, 0);
        ohd ohdVar6 = new ohd("FIXED64", 5, phdVar, 1);
        ohd ohdVar7 = new ohd("FIXED32", 6, phdVar2, 5);
        ohd ohdVar8 = new ohd("BOOL", 7, phd.e, 0);
        khd khdVar = new khd("STRING", 8, phd.f, 2);
        c = khdVar;
        phd phdVar3 = phd.r;
        lhd lhdVar = new lhd("GROUP", 9, phdVar3, 3);
        d = lhdVar;
        mhd mhdVar = new mhd("MESSAGE", 10, phdVar3, 2);
        e = mhdVar;
        f = new ohd[]{ohdVar, ohdVar2, ohdVar3, ohdVar4, ohdVar5, ohdVar6, ohdVar7, ohdVar8, khdVar, lhdVar, mhdVar, new nhd("BYTES", 11, phd.h, 2), new ohd("UINT32", 12, phdVar2, 0), new ohd("ENUM", 13, phd.n, 0), new ohd("SFIXED32", 14, phdVar2, 5), new ohd("SFIXED64", 15, phdVar, 1), new ohd("SINT32", 16, phdVar2, 0), new ohd("SINT64", 17, phdVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ohd(String str, int i, phd phdVar, int i2) {
        this.a = phdVar;
        this.b = i2;
    }

    public static ohd valueOf(String str) {
        return (ohd) Enum.valueOf(ohd.class, str);
    }

    public static ohd[] values() {
        return (ohd[]) f.clone();
    }
}
