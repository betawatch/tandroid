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
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class nbd {
    public static final jbd c;
    public static final kbd d;
    public static final lbd e;
    public static final /* synthetic */ nbd[] f;
    public final obd a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    nbd EF0;

    /* JADX INFO: Fake field, exist only in values array */
    nbd EF1;

    /* JADX INFO: Fake field, exist only in values array */
    nbd EF2;

    static {
        nbd nbdVar = new nbd("DOUBLE", 0, obd.d, 1);
        nbd nbdVar2 = new nbd("FLOAT", 1, obd.c, 5);
        obd obdVar = obd.b;
        nbd nbdVar3 = new nbd("INT64", 2, obdVar, 0);
        nbd nbdVar4 = new nbd("UINT64", 3, obdVar, 0);
        obd obdVar2 = obd.a;
        nbd nbdVar5 = new nbd("INT32", 4, obdVar2, 0);
        nbd nbdVar6 = new nbd("FIXED64", 5, obdVar, 1);
        nbd nbdVar7 = new nbd("FIXED32", 6, obdVar2, 5);
        nbd nbdVar8 = new nbd("BOOL", 7, obd.e, 0);
        jbd jbdVar = new jbd("STRING", 8, obd.f, 2);
        c = jbdVar;
        obd obdVar3 = obd.r;
        kbd kbdVar = new kbd("GROUP", 9, obdVar3, 3);
        d = kbdVar;
        lbd lbdVar = new lbd("MESSAGE", 10, obdVar3, 2);
        e = lbdVar;
        f = new nbd[]{nbdVar, nbdVar2, nbdVar3, nbdVar4, nbdVar5, nbdVar6, nbdVar7, nbdVar8, jbdVar, kbdVar, lbdVar, new mbd("BYTES", 11, obd.h, 2), new nbd("UINT32", 12, obdVar2, 0), new nbd("ENUM", 13, obd.n, 0), new nbd("SFIXED32", 14, obdVar2, 5), new nbd("SFIXED64", 15, obdVar, 1), new nbd("SINT32", 16, obdVar2, 0), new nbd("SINT64", 17, obdVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public nbd(String str, int i, obd obdVar, int i2) {
        this.a = obdVar;
        this.b = i2;
    }

    public static nbd valueOf(String str) {
        return (nbd) Enum.valueOf(nbd.class, str);
    }

    public static nbd[] values() {
        return (nbd[]) f.clone();
    }
}
