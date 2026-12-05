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
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class hbd {
    public static final dbd c;
    public static final ebd d;
    public static final fbd e;
    public static final /* synthetic */ hbd[] f;
    public final ibd a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    hbd EF0;

    /* JADX INFO: Fake field, exist only in values array */
    hbd EF1;

    /* JADX INFO: Fake field, exist only in values array */
    hbd EF2;

    static {
        hbd hbdVar = new hbd("DOUBLE", 0, ibd.d, 1);
        hbd hbdVar2 = new hbd("FLOAT", 1, ibd.c, 5);
        ibd ibdVar = ibd.b;
        hbd hbdVar3 = new hbd("INT64", 2, ibdVar, 0);
        hbd hbdVar4 = new hbd("UINT64", 3, ibdVar, 0);
        ibd ibdVar2 = ibd.a;
        hbd hbdVar5 = new hbd("INT32", 4, ibdVar2, 0);
        hbd hbdVar6 = new hbd("FIXED64", 5, ibdVar, 1);
        hbd hbdVar7 = new hbd("FIXED32", 6, ibdVar2, 5);
        hbd hbdVar8 = new hbd("BOOL", 7, ibd.e, 0);
        dbd dbdVar = new dbd("STRING", 8, ibd.f, 2);
        c = dbdVar;
        ibd ibdVar3 = ibd.r;
        ebd ebdVar = new ebd("GROUP", 9, ibdVar3, 3);
        d = ebdVar;
        fbd fbdVar = new fbd("MESSAGE", 10, ibdVar3, 2);
        e = fbdVar;
        f = new hbd[]{hbdVar, hbdVar2, hbdVar3, hbdVar4, hbdVar5, hbdVar6, hbdVar7, hbdVar8, dbdVar, ebdVar, fbdVar, new gbd("BYTES", 11, ibd.h, 2), new hbd("UINT32", 12, ibdVar2, 0), new hbd("ENUM", 13, ibd.n, 0), new hbd("SFIXED32", 14, ibdVar2, 5), new hbd("SFIXED64", 15, ibdVar, 1), new hbd("SINT32", 16, ibdVar2, 0), new hbd("SINT64", 17, ibdVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hbd(String str, int i, ibd ibdVar, int i2) {
        this.a = ibdVar;
        this.b = i2;
    }

    public static hbd valueOf(String str) {
        return (hbd) Enum.valueOf(hbd.class, str);
    }

    public static hbd[] values() {
        return (hbd[]) f.clone();
    }
}
