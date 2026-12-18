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
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class pod {
    public static final lod c;
    public static final mod d;
    public static final nod e;
    public static final /* synthetic */ pod[] f;
    public final qod a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    pod EF0;

    /* JADX INFO: Fake field, exist only in values array */
    pod EF1;

    /* JADX INFO: Fake field, exist only in values array */
    pod EF2;

    static {
        pod podVar = new pod("DOUBLE", 0, qod.d, 1);
        pod podVar2 = new pod("FLOAT", 1, qod.c, 5);
        qod qodVar = qod.b;
        pod podVar3 = new pod("INT64", 2, qodVar, 0);
        pod podVar4 = new pod("UINT64", 3, qodVar, 0);
        qod qodVar2 = qod.a;
        pod podVar5 = new pod("INT32", 4, qodVar2, 0);
        pod podVar6 = new pod("FIXED64", 5, qodVar, 1);
        pod podVar7 = new pod("FIXED32", 6, qodVar2, 5);
        pod podVar8 = new pod("BOOL", 7, qod.e, 0);
        lod lodVar = new lod("STRING", 8, qod.f, 2);
        c = lodVar;
        qod qodVar3 = qod.r;
        mod modVar = new mod("GROUP", 9, qodVar3, 3);
        d = modVar;
        nod nodVar = new nod("MESSAGE", 10, qodVar3, 2);
        e = nodVar;
        f = new pod[]{podVar, podVar2, podVar3, podVar4, podVar5, podVar6, podVar7, podVar8, lodVar, modVar, nodVar, new ood("BYTES", 11, qod.h, 2), new pod("UINT32", 12, qodVar2, 0), new pod("ENUM", 13, qod.n, 0), new pod("SFIXED32", 14, qodVar2, 5), new pod("SFIXED64", 15, qodVar, 1), new pod("SINT32", 16, qodVar2, 0), new pod("SINT64", 17, qodVar, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public pod(String str, int i, qod qodVar, int i2) {
        this.a = qodVar;
        this.b = i2;
    }

    public static pod valueOf(String str) {
        return (pod) Enum.valueOf(pod.class, str);
    }

    public static pod[] values() {
        return (pod[]) f.clone();
    }
}
